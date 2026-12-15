package com.example.finalpractice.controller;


import com.example.finalpractice.dto.Likes;
import com.example.finalpractice.service.LikeService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/post")
public class LikeController {
    private final LikeService likeService;

    public LikeController(LikeService likeService) { this.likeService = likeService; }

    @PostMapping("/{postId}/like")
    public ResponseEntity<Void> insertLike(@PathVariable Long postId,
                                            @RequestBody Likes likes) {
        likes.setPostId(postId);
        likeService.insertLike(likes);


        return ResponseEntity.noContent().build();
    }
}
