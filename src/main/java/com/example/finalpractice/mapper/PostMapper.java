package com.example.finalpractice.mapper;


import com.example.finalpractice.dto.Posts;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

@Mapper
public interface PostMapper {
    @Insert("INSERT INTO posts (user_id,content) VALUES (#{userId}, #{content})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertPost(Posts posts);
}
