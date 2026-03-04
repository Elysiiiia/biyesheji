package com.example.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 评论表
 * @TableName comments
 */
@TableName(value ="comments")
@Data
public class Comments implements Serializable {
    /**
     * 评论id
     */
    @TableId(value = "comment_id", type = IdType.AUTO)
    private Long comment_id;

    /**
     * 商品id
     */
    @TableField(value = "products_id")
    private Long products_id;

    /**
     * 用户id
     */
    @TableField(value = "user_id")
    private Long user_id;

    /**
     * 评论内容
     */
    @TableField(value = "comment_content")
    private String comment_content;

    /**
     * 评价等级
     */
    @TableField(value = "ranting")
    private Integer ranting;

    /**
     * 情感标签
     */
    @TableField(value = "sentiment_label")
    private String sentiment_label;

    /**
     * 情感评分
     */
    @TableField(value = "sentiment_score")
    private Integer sentiment_score;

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