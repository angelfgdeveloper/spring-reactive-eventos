package com.angelfg.eventos.repositories;

import com.angelfg.eventos.models.entities.UserEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface UserRepository extends ReactiveCrudRepository<UserEntity, Long> {
    Mono<Boolean> existsByUsernameIgnoreCase(String username);
}
