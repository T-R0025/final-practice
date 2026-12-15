package com.example.finalpractice.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Comment {
    private long id;
    private long postId;
    private long userId;
    private String content;
    private LocalDateTime commentDate;
}
