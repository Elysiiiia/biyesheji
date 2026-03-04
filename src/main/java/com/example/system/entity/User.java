package com.example.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("user")
public class User {
    @TableId(type = IdType.AUTO)
    private int userId;

    private String userName;

    private String account;

    private String password;

    private String avatarUrl;

    private String userProfile;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    @TableLogic
    private int delFlag;
}
