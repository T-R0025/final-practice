package com.example.finalpractice.controller;


import com.example.finalpractice.dto.Posts;
import com.example.finalpractice.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/post")
public class PostController {
    private PostService postService;

    public PostController(PostService postService) { this.postService = postService; }


    @PostMapping
    public ResponseEntity<Posts> insertPost(@RequestBody Posts posts, UriComponentsBuilder uriBuilder) {
        Posts createdPosts =  postService.insertPost(posts);

        URI location = uriBuilder.path("/api/post/{id}").buildAndExpand(createdPosts.getId()).toUri();

        return ResponseEntity.created(location).body(createdPosts);
    }
}
