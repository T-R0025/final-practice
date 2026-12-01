package com.example.finalpractice.repository;


import com.example.finalpractice.dto.Users;
import com.example.finalpractice.mapper.SnsMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SnsRepository {
    private final SnsMapper snsMapper;

    public SnsRepository(SnsMapper snsMapper) {this.snsMapper = snsMapper;}

    public List<Users> findAllUsers() {return snsMapper.findAllUsers();}
}
