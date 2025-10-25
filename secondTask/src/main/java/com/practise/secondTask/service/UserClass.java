package com.practise.secondTask.service;

import com.practise.secondTask.model.User;
import com.practise.secondTask.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;

@Service
public class UserClass {

    @Autowired
    private UserRepository userRepository;
    public void setData(User user){
        userRepository.save(user);
    }
    public List<User> allUser(){
        return userRepository.findAll();
    }
    @Transactional
    public void deleteUser(int rollno){
//        return userRepository.deleteByRollno(rollno);
        User user = userRepository.findByRollno(rollno);
        userRepository.delete(user);
//        return user;
    }

}
