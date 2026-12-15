package com.example.finalpractice.mapper;

import com.example.finalpractice.dto.Likes;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;


@Mapper
public interface LikeMapper {
    @Insert("INSERT INTO likes (user_id, post_id) VALUES (#{userId}, #{postId}) ON CONFLICT DO NOTHING")
    int insertLike(@Param("userId") Long userId, @Param("postId") Long postId);
}
