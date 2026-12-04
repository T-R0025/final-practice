package com.example.finalpractice.mapper;

import com.example.finalpractice.dto.Likes;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;


@Mapper
public interface LikeMapper {
    @Insert("INSERT INTO likes (post_id) VALUES (#postId)")
    @Options(useGeneratedKeys = true, keyProperty = "userId")
    int insertLike(@Param("postId") Likes postId);
}
