package com.example.finalpractice.mapper;


import com.example.finalpractice.dto.Follows;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface FollowMapper {
    @Insert("INSERT INTO follows (followee_id, follower_id) VALUES (#{followeeId}, #{followerId}) ON CONFLICT DO NOTHING")
    int insertFollower(Follows follows);
}
