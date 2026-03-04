package com.example.system.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import lombok.Data;

import java.time.LocalDateTime;
@Data
@TableName("products")
public class Products {
    @TableId(type = IdType.AUTO)
    private int productId;

    private String shopName;

    private String productName;

    private String price;

    private String text;

    private int categoryId;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    @TableLogic
    private int del_flag;

}
