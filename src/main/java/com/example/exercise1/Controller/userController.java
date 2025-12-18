package com.example.exercise1.Controller;

import com.example.exercise1.dto.UserDto;
import com.example.exercise1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping(value = "api/v1")

public class userController {
    @Autowired
    private UserService userService;

    @GetMapping (value = "/getUser")
    public List<UserDto> getUser() {
        return userService.getAllUsers();
    }

}
