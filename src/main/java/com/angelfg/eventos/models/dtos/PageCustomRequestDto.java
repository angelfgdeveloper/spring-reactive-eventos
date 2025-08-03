package com.angelfg.eventos.models.dtos;

import java.util.Optional;

public record PageCustomRequestDto(int page, int size, String sort) {
    public static PageCustomRequestDto of(
            Optional<Integer> page,
            Optional<Integer> size,
            Optional<String> sort
    ) {
        return new PageCustomRequestDto(
                page.orElse(0),
                size.orElse(10),
                sort.orElse("id,asc")
        );
    }
}
