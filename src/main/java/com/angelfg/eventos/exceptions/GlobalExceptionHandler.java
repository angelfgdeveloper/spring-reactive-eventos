package com.angelfg.eventos.exceptions;

import com.angelfg.eventos.exceptions.errors.UserAlreadyExistsException;
import com.angelfg.eventos.models.error.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import reactor.core.publisher.Mono;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExistsException.class)
    public Mono<ResponseEntity<ErrorResponseDto>> handleUserAlreadyExistsException(UserAlreadyExistsException ex) {
        return Mono.just(ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(ErrorResponseDto.builder()
                        .status(HttpStatus.CONFLICT.value())
                        .title(HttpStatus.CONFLICT.name())
                        .error(ex.getMessage())
                        .build()));
    }

}
