package com.example.system.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户信息表
 * @TableName products
 */
@TableName(value ="products")
@Data
public class Products implements Serializable {
    /**
     * 商品id
     */
    @TableId(value = "product_id")
    private Long product_id;

    /**
     * 店铺名称
     */
    @TableField(value = "shop_name")
    private String shop_name;

    /**
     * 商品名称
     */
    @TableField(value = "product_name")
    private String product_name;

    /**
     * 价格
     */
    @TableField(value = "price")
    private String price;

    /**
     * 商品描述
     */
    @TableField(value = "product_desc")
    private String product_desc;

    /**
     * 商品分类id
     */
    @TableField(value = "category_id")
    private Long category_id;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    private Date create_time;

    /**
     * 更新时间
     */
    @TableField(value = "update_time")
    private Date update_time;

    /**
     * 是否删除
     */
    @TableField(value = "del_flag")
    private Integer del_flag;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

}