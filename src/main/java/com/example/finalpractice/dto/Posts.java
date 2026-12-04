package com.example.finalpractice.dto;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class Posts {
    private long id;
    private long userId;
    private String content;
    private LocalDateTime postDate;
}