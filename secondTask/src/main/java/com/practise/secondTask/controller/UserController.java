package com.practise.secondTask.controller;

import com.practise.secondTask.model.User;
import com.practise.secondTask.service.UserClass;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class UserController {
    @Autowired
    private UserClass userClass;

    @GetMapping("/register")
    public String register(){
        System.out.println("registered successfully");
        return  "register";
    }

    @PostMapping("/submitForm")
    public String submitform(@ModelAttribute User user, Model model){
        System.out.println("success");
        System.out.println(user);
        model.addAttribute("userdetails",user);
        userClass.setData(user);
        return "success";
    }

    @GetMapping("/userDetails")
    public String allUserDetails(Model model){
        List<User> users = userClass.allUser();
        model.addAttribute("users",users);
        return "allusers";
    }


    @GetMapping("/deleteUser/{rollno}")
    public String deleteUsersDetail(@PathVariable int rollno){
        userClass.deleteUser(rollno);
        return "redirect:/userDetails"; // reloads the updated list
    }



}
