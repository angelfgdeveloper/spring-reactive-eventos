package com.angelfg.eventos.models.dtos;

import lombok.Data;

import java.io.Serializable;

@Data
public class UserResponseDto implements Serializable {
    private Long id;
    private String username;
    private String email;
    private String name;
    private String firstName;
    private String lastName;
}
