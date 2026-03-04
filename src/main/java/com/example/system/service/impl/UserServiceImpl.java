package com.example.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.system.Exception.BusinessException;
import com.example.system.common.ErrorCode;
import com.example.system.domain.User;
import com.example.system.mapper.UserMapper;
import com.example.system.service.UserService;

import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

/**
* @author 11368
* @description 针对表【user(用户信息表)】的数据库操作Service实现
* @createDate 2026-03-03 11:58:08
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService {

    private final UserMapper userMapper;

    /**
     * 盐，混淆密码
     */
    private static final String SALT="sunpeiyuan";

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public User register(String account, String password) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<User>();
        queryWrapper.eq("account",account);
        Long count=userMapper.selectCount(queryWrapper);
        if(count>0){
            throw new BusinessException(ErrorCode.PARAMS_ERROR,"账号已存在");
        }

        String encryptPassword= DigestUtils.md5DigestAsHex((SALT+password).getBytes());

        User user=new User();
        user.setAccount(account);
        user.setPassword(encryptPassword);
        boolean saveResult=this.save(user);
        if(!saveResult){
            throw new BusinessException(ErrorCode.SYSTEM_ERROR,"注册失败");
        }
        return user;
    }
}




