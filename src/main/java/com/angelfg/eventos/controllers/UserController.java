package com.angelfg.eventos.controllers;

import com.angelfg.eventos.models.dtos.PageCustomRequestDto;
import com.angelfg.eventos.models.dtos.UserDto;
import com.angelfg.eventos.models.dtos.UserRequestDto;
import com.angelfg.eventos.services.user.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<Mono<UserDto>> createUser(@Valid @RequestBody UserRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(dto));
    }

    @GetMapping
    public ResponseEntity<Flux<UserDto>> findAll(
            @RequestParam Optional<Integer> page,
            @RequestParam Optional<Integer> size,
            @RequestParam Optional<String> sort
    ) {
        PageCustomRequestDto request = PageCustomRequestDto.of(page, size, sort);
        return ResponseEntity.ok(userService.findAll(request));
    }

}
