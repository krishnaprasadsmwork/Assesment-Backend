package com.softdelete.assesment.service;


import com.softdelete.assesment.entity.User;
import com.softdelete.assesment.enums.status;
import com.softdelete.assesment.repository.userRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class userService {

    private final userRepository userRepository;

    public userService(userRepository userRepository){
        this.userRepository=userRepository;
    }

    public List<User> getAllUser(){
        return userRepository.findAll();
    }

    public List<User> getActiveOnly(){
        return userRepository.findByStatus(status.ACTIVE);
    }

    public User createUser(User user){
        user.setStatus(status.ACTIVE);
        return userRepository.save(user);
    }

    public User deleteUser(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setStatus(status.DELETE);
        return userRepository.save(user);
    }
}
