package com.example.finalpractice.controller;


import com.example.finalpractice.dto.Users;
import com.example.finalpractice.service.SnsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/sns")
public class SnsController {
    private final SnsService snsService;

    public SnsController(SnsService snsService) { this.snsService = snsService; }

    @GetMapping
    public ResponseEntity<List<Users>> findAllUsers() {
        List<Users> users = snsService.findAllUsers();

        return ResponseEntity.ok(users);
    }
}
