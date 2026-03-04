package com.example.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.system.domain.Comments;
import org.apache.ibatis.annotations.Mapper;

/**
* @author 11368
* @description 针对表【comments(评论表)】的数据库操作Mapper
* @createDate 2026-03-03 11:58:04
* @Entity generator.domain.Comments
*/
@Mapper
public interface CommentsMapper extends BaseMapper<Comments> {

}




