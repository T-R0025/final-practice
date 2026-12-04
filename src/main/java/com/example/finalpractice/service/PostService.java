package com.example.finalpractice.service;


import com.example.finalpractice.dto.Posts;
import com.example.finalpractice.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PostService {
    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) { this.postRepository = postRepository; }

    @Transactional
    public Posts insertPost(Posts posts) {
        if(posts.getContent() == null || posts.getContent().isEmpty()) {
            System.out.println("Post content is empty");
        }
        postRepository.insertPost(posts);

        return posts;
    }
}
