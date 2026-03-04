package com.example.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.system.domain.User;
import org.apache.ibatis.annotations.Mapper;


/**
* @author 11368
* @description 针对表【user(用户信息表)】的数据库操作Mapper
* @createDate 2026-03-03 11:58:08
* @Entity generator.domain.User
*/
@Mapper
public interface UserMapper extends BaseMapper<User> {

}




