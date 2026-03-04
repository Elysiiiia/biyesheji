package com.example.system;

import com.example.system.mapper.CommentsMapper;
import com.example.system.mapper.UserMapper;
import com.example.system.entity.User;
import com.example.system.service.UserService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class sqltest {

    @Resource
    private CommentsMapper commentsMapper;
    @Resource
    private UserService userService;

    @Test
    void sqlAdd(){
        User user = new User();
        user.setUserName("test");
        user.setAvatarUrl("avatar");

        userService.save(user);
    }
    
}
