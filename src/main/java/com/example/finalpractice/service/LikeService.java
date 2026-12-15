package com.example.finalpractice.service;


import com.example.finalpractice.dto.Likes;
import com.example.finalpractice.repository.LikeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LikeService {
    private final LikeRepository likeRepository;
    public LikeService(LikeRepository likeRepository) { this.likeRepository = likeRepository; }

    @Transactional
    public Likes insertLike(Likes likes) {
        if (likes.getLikeDate() == null) {
            System.out.println("いいねするコンテンツがないで");
        }

        likeRepository.insertLike(likes);

        return likes;
    }
}
