package com.example.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("comments")
public class Comments {
    @TableId(type = IdType.AUTO)
    private int commentId;

    private int productId;

    private int userId;

    private String commentContent;

    private int ranting;

    private String sentimentLabel;

    private String sentimentScore;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    @TableLogic
    private int delFlag;
}
