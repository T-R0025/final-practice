package com.example.finalpractice.dto;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class Post {
    private int id;
    private int userId;
    private String content;
    private LocalDateTime postDate;
}