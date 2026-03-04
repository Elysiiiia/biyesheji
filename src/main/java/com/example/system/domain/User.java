package com.example.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.Getter;

import java.util.Date;

/**
 * 用户信息表
 * @TableName user
 */
@Data
@TableName(value ="user")
public class User {
    /**
     * 用户主键ID
     * -- GETTER --
     *  用户主键ID

     */
    @TableId(type = IdType.AUTO)
    private Long userId;

    /**
     * 用户账号
     * -- GETTER --
     *  用户账号

     */
    private String account;

    /**
     * 用户密码
     * -- GETTER --
     *  用户密码

     */
    private String password;

    /**
     * 用户名称
     * -- GETTER --
     *  用户名称

     */
    private String userName;

    /**
     * 用户头像
     * -- GETTER --
     *  用户头像

     */
    private String avatarUrl;

    /**
     * 用户简介
     * -- GETTER --
     *  用户简介

     */
    private String userProfile;

    /**
     * 创建时间
     * -- GETTER --
     *  创建时间

     */
    private Date createTime;

    /**
     * 更新时间
     * -- GETTER --
     *  更新时间

     */
    private Date updateTime;

    /**
     * 是否删除
     * -- GETTER --
     *  是否删除

     */
    private Integer delFlag;

    /**
     * 用户主键ID
     */
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    /**
     * 用户账号
     */
    public void setAccount(String account) {
        this.account = account;
    }

    /**
     * 用户密码
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * 用户名称
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * 用户头像
     */
    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    /**
     * 用户简介
     */
    public void setUserProfile(String userProfile) {
        this.userProfile = userProfile;
    }

    /**
     * 创建时间
     */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    /**
     * 更新时间
     */
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    /**
     * 是否删除
     */
    public void setDelFlag(Integer delFlag) {
        this.delFlag = delFlag;
    }

}