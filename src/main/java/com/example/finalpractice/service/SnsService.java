package com.example.finalpractice.service;


import com.example.finalpractice.dto.Users;
import com.example.finalpractice.repository.SnsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SnsService {

    private final SnsRepository snsRepository;

    public SnsService(SnsRepository snsRepository) { this.snsRepository = snsRepository; }

    public List<Users> findAllUsers() {return snsRepository.findAllUsers();}
}
