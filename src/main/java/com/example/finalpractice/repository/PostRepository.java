package com.example.finalpractice.repository;


import com.example.finalpractice.dto.Posts;
import com.example.finalpractice.mapper.PostMapper;
import org.springframework.stereotype.Repository;

@Repository
public class PostRepository {
    private final PostMapper postMapper;

    public PostRepository(PostMapper postMapper) { this.postMapper = postMapper; }


    public void insertPost(Posts posts) {
        postMapper.insertPost(posts);
    }
}
