package com.example.finalpractice.dto;

import lombok.Data;

import java.time.LocalDate;


@Data
public class Follows {
    private long followerId;
    private long followeeId;
    private LocalDate followDate;
}
