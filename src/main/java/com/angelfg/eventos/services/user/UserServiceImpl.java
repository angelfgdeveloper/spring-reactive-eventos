package com.angelfg.eventos.services.user;

import com.angelfg.eventos.exceptions.errors.UserAlreadyExistsException;
import com.angelfg.eventos.mappers.UserMapper;
import com.angelfg.eventos.models.dtos.PageCustomRequestDto;
import com.angelfg.eventos.models.dtos.UserDto;
import com.angelfg.eventos.models.dtos.UserRequestDto;
import com.angelfg.eventos.models.entities.UserEntity;
import com.angelfg.eventos.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

import static com.angelfg.eventos.utils.ConditionsUtil.validateField;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final DatabaseClient databaseClient;
    private final UserMapper userMapper;

    @Override
    public Mono<UserDto> save(UserRequestDto dto) {
        log.info("create user {}", dto.toString());

        UserEntity entity = userMapper.toEntity(dto);
        entity.setActive(true);
        entity.setCreatedBy("system");
        entity.setCreatedDate(LocalDateTime.now());
        entity.setLastModifiedBy("system");
        entity.setLastModifiedDate(LocalDateTime.now());

        return userRepository.save(entity)
                .map(userMapper::toDto);
    }

    @Override
    public Mono<UserDto> create(UserRequestDto dto) {

        return userRepository.existsByUsernameIgnoreCase(dto.getUsername())
                .flatMap(exists -> {
                    if (exists) throw new UserAlreadyExistsException("El username ya esta en uso.");

                    UserRequestDto user = UserRequestDto.builder()
                            .username(dto.getUsername())
                            .email(dto.getEmail())
                            .password(dto.getPassword())
                            .name(dto.getName())
                            .firstName(dto.getFirstName())
                            .lastName(dto.getLastName())
                            .build();

                    return save(user);
                });
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<UserDto> findAll(PageCustomRequestDto dto) {
        int offset = dto.page() * dto.size();

        String param = dto.sort();
        String[] parts = param.split(",");
        String field = validateField(parts[0]);
        String direction = parts.length > 1 && parts[1].equalsIgnoreCase("desc") ? "DESC" : "ASC";
        String orderBy = field + " " + direction;

        String sql = String.format("SELECT * FROM users ORDER BY %s LIMIT :limit OFFSET :offset", orderBy);

        Flux<UserEntity> users = databaseClient.sql(sql)
                .bind("limit", dto.size())
                .bind("offset", offset)
                .map((row, meta) -> UserEntity.builder()
                        .id(row.get("id", Long.class))
                        .name(row.get("name", String.class))
                        .username(row.get("username", String.class))
                        .firstName(row.get("first_name", String.class))
                        .lastName(row.get("last_name", String.class))
                        .email(row.get("email", String.class))
                        .active(row.get("active", Boolean.class))
                        .createdBy(row.get("created_by", String.class))
                        .createdDate(row.get("created_date", LocalDateTime.class))
                        .lastModifiedBy(row.get("last_modified_by", String.class))
                        .lastModifiedDate(row.get("last_modified_date", LocalDateTime.class))
                        .build())
                .all();

        return users.map(userMapper::toDto);
    }

}
