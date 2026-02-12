package com.example.backend.service;

import com.example.backend.Entity.User;
import com.example.backend.repositroy.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository UserRepository;

    public User adduser(User user){
        return UserRepository.save(user);
    }

    public User updateuser(String id , User user){

        User existing = UserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existing.setName(user.getName());

        return UserRepository.save(existing);
    }


    public List<User> getalluser(){
        return UserRepository.findAll();
    }

    public User getuserbyid(String id){
        return UserRepository .findById(id).orElse(null);
    }

    public void deleteuser(String id){
        UserRepository.deleteById(id);
    }
}
