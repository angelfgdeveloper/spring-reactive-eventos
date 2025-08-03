package com.angelfg.eventos.models.entities;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.io.Serializable;
import java.time.LocalDateTime;

@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
public class UserEntity implements Serializable {

    @Id
    private Long id;

    private String username;

    private String email;

    @Column("password_hash")
    private String password;

    private Boolean active;
    private String name;

    @Column("first_name")
    private String firstName;

    @Column("last_name")
    private String lastName;

    @Column("created_by")
    private String createdBy;

    @Column("created_date")
    private LocalDateTime createdDate;

    @Column("last_modified_by")
    private String lastModifiedBy;

    @Column("last_modified_date")
    private LocalDateTime lastModifiedDate;

}