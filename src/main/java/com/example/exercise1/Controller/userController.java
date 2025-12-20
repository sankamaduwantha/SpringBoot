package com.example.exercise1.Controller;

import com.example.exercise1.dto.UserDto;
import com.example.exercise1.model.UserModel;
import com.example.exercise1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping(value ="/user/{userId}")
    public UserDto getUserById(@PathVariable Integer userId){
        return userService.getUserById(userId);
    }


    @PostMapping(value = "/addUser")
    public UserDto saveuser(@RequestBody UserDto userDto){
        return userService.saveuser(userDto);
    }

    @PutMapping(value = "/updateuser")
    public UserDto updateuser(@RequestBody UserDto userDto){
        return userService.updateuser(userDto);
    }

    @DeleteMapping(value = "/deleteuser")
    public String deleteuser(@RequestBody UserDto userDto){
        return userService.deleteuser(userDto);
    }


}
