package com.example.finalpractice.dto;

import lombok.Data;

import java.time.LocalDate;


@Data
public class Follows {
    private int followerId;
    private int followeeId;
    private LocalDate followDate;
}
