package com.example.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.example.system.domain.Comments;
import com.example.system.mapper.CommentsMapper;
import com.example.system.service.CommentsService;
import org.springframework.stereotype.Service;

/**
* @author 11368
* @description 针对表【comments(评论表)】的数据库操作Service实现
* @createDate 2026-03-03 11:58:04
*/
@Service
public class CommentsServiceImpl extends ServiceImpl<CommentsMapper, Comments>
    implements CommentsService {

}




