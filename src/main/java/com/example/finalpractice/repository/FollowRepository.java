package com.example.finalpractice.repository;


import com.example.finalpractice.dto.Follows;
import com.example.finalpractice.mapper.FollowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class FollowRepository {
    public final FollowMapper followMapper;

    public FollowRepository(FollowMapper followMapper) { this.followMapper = followMapper; }
    public void insertFollower(Follows follows) {
        followMapper.insertFollower(follows);
    }
}
