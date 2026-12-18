package com.example.finalpractice.controller;


import com.example.finalpractice.service.FollowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class FollowController {
    private final FollowService followService;
    public FollowController(FollowService followService) { this.followService = followService; }

    @PostMapping("/user/{followeeId}/follow")
    public ResponseEntity<Void> follow(@PathVariable Long followeeId,
                                       @RequestParam Long userId) {
        followService.insertFollower(userId, followeeId);
        return ResponseEntity.noContent().build();
    }
}
