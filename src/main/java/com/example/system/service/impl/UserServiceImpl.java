package com.example.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.system.entity.User;
import com.example.system.mapper.UserMapper;
import com.example.system.service.UserService;

import org.springframework.stereotype.Service;

/**
* @author 11368
* @description 针对表【user(用户信息表)】的数据库操作Service实现
* @createDate 2026-03-03 11:58:08
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService {

}




