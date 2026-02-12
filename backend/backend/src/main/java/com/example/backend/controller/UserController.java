package com.example.backend.controller;

import com.example.backend.Entity.User;
import com.example.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")

public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userService.getalluser();
    }

    @GetMapping("/user/{id}")
    public User getUserById(@PathVariable String id) {
        return userService.getuserbyid(id);
    }

    @PostMapping("/add")
    public User addUser(@RequestBody User user) {
        return userService.adduser(user);
    }

    @PutMapping("/update/{id}")
    public User updateUser(@PathVariable String id , @RequestBody User user){
        return userService.updateuser(id, user);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteUser(@PathVariable String id){
        userService.deleteuser(id);
    }
}
