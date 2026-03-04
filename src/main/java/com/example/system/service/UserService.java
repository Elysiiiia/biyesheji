package com.example.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.system.domain.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService extends IService<User> {

    public User register(String account, String password);


}
