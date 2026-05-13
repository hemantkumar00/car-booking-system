package com.study.controllers;

import com.study.dtos.CreateUserRequestDto;
import com.study.dtos.CreateUserResponseDto;
import com.study.dtos.ResponseStatus;
import com.study.models.User;
import com.study.services.UserService;

public class UserController {

    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    public CreateUserResponseDto createUser(CreateUserRequestDto requestDto){
        CreateUserResponseDto responseDto = new CreateUserResponseDto();
        try {
            User user = userService.createOrGetUser(requestDto.getEmail());
            responseDto.setUserId(user.getId());
            responseDto.setStatus(ResponseStatus.SUCCESS);
            responseDto.setMessage("User created successfully");
        } catch (Exception e){
            responseDto.setMessage(e.getMessage());
            responseDto.setStatus(ResponseStatus.FAILURE);
        }
        return responseDto;
    }
}
