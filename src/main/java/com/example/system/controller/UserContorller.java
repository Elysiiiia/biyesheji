package com.example.system.controller;

import com.example.system.Exception.BusinessException;
import com.example.system.common.BaseResponse;
import com.example.system.common.ErrorCode;
import com.example.system.domain.User;
import com.example.system.domain.request.UserRegisterRequest;
import com.example.system.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class UserContorller {

    @Resource
    UserService userService;

    @PostMapping
    public BaseResponse<User> register(@RequestBody UserRegisterRequest userRegisterRequest) {
        if(userRegisterRequest == null){
            throw new BusinessException(ErrorCode.NULL_ERROR);
        }
        String account = userRegisterRequest.getAccount();
        String password = userRegisterRequest.getPassword();
        if(account == null || account.isEmpty() ||
           password == null || password.isEmpty())
        {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        User user=userService.register(account,password);
        return new BaseResponse<>(200, user);
    }
}
