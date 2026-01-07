package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.UserEntity;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserEntity saveUser(UserEntity user) {
        return userRepository.save(user);   // ✅ works
    }

    public UserEntity getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }
    
    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }
}
 