package com.example.finalpractice.dto;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class Likes {
    private int userId;
    private int postId;
    private LocalDateTime likeDate;
}
