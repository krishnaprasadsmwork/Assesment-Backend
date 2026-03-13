package com.softdelete.assesment.controller;

import com.softdelete.assesment.entity.User;
import com.softdelete.assesment.service.userService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin("*")
@RestController
@RequestMapping("/api")
public class userController {
    private userService userService;

    public userController(userService userService){
        this.userService=userService;
    }

    @GetMapping("/getUser")
    public List<User> getAllUser(){
        return userService.getAllUser();
    }

    @GetMapping("/activeOnly")
    public List<User> getActiveOnly(){
        return userService.getActiveOnly();
    }

    @PostMapping("/newUser")
    public User createUser(@RequestBody User user){
        return userService.createUser(user);
    }

    @DeleteMapping("/{id}")
    public User deleteUser(@PathVariable Long id){
        return userService.deleteUser(id);
    }
}
