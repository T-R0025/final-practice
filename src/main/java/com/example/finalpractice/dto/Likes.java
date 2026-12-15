package com.example.finalpractice.dto;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class Likes {
    private long userId;
    private long postId;
    private LocalDateTime likeDate;
}
