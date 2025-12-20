package com.example.exercise1.service;

import com.example.exercise1.dto.UserDto;
import com.example.exercise1.model.UserModel;
import com.example.exercise1.repo.UserRepo;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ModelMapper modelMapper;

    public List<UserDto> getAllUsers() {
        List<UserModel>userList = userRepo.findAll();
        return modelMapper.map(userList, new TypeToken<List<UserDto>>() {}.getType());//This line is used with ModelMapper to//
        // convert a list of entities into a list of DTOs.
        //map(source, destinationType) converts one object type to another.
        //Here, it converts User entities → UserDto objects.
    }

    public UserDto getUserById(Integer userId){
         UserModel user = userRepo.getUserById(userId);
         return modelMapper.map(user, UserDto.class);
    }



    public UserDto saveuser(UserDto userDto){
         userRepo.save(modelMapper.map(userDto, UserModel.class));
         return userDto;
    }

    public UserDto updateuser(UserDto userDto){
        userRepo.save(modelMapper.map(userDto, UserModel.class));
        return userDto;
    }

    public String deleteuser(UserDto userDto){
        userRepo.delete(modelMapper.map(userDto,UserModel.class));
        return "Delete Successfully";
    }


}
