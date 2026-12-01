package com.example.finalpractice.mapper;


import com.example.finalpractice.dto.Users;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SnsMapper {

    @Select("SELECT id, username, email, password_hash, display_name, bio, created_at FROM users ORDER BY created_at DESC")
    List<Users> findAllUsers();
}
