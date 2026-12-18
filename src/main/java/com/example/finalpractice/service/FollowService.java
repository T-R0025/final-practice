package com.example.finalpractice.service;


import com.example.finalpractice.dto.Follows;
import com.example.finalpractice.repository.FollowRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FollowService {
    public final FollowRepository followRepository;
    public FollowService(FollowRepository followRepository) { this.followRepository = followRepository; }

    @Transactional
    public void insertFollower(Long followerId, Long followeeId) {
        if (followerId.equals(followeeId)) {
            throw new IllegalArgumentException("自分自身はフォローできません");
        }
        Follows follows = new Follows();
        follows.setFollowerId(followerId);
        follows.setFolloweeId(followeeId);
        followRepository.insertFollower(follows);
    }
}
