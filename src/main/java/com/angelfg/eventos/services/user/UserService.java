package com.angelfg.eventos.services.user;

import com.angelfg.eventos.models.dtos.PageCustomRequestDto;
import com.angelfg.eventos.models.dtos.UserDto;
import com.angelfg.eventos.models.dtos.UserRequestDto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserService {
    Mono<UserDto> save(UserRequestDto dto);
    Mono<UserDto> create(UserRequestDto dto);
    Flux<UserDto> findAll(PageCustomRequestDto dto);
}
