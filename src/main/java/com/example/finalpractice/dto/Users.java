package com.example.finalpractice.dto;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class Users {
    private long id;
    private String username;
    private String email;
    private String passwordHash;
    private String displayName;
    private String bio;
    private LocalDateTime createdAt;
}
