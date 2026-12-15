package com.example.finalpractice.repository;


import com.example.finalpractice.dto.Likes;
import com.example.finalpractice.mapper.LikeMapper;
import org.springframework.stereotype.Repository;

@Repository
public class LikeRepository {
    private final LikeMapper likeMapper;
    public LikeRepository(LikeMapper likeMapper) { this.likeMapper = likeMapper; }

    public void insertLike(Likes likes){
        likeMapper.insertLike(likes.getUserId(),likes.getPostId());
    }
}
