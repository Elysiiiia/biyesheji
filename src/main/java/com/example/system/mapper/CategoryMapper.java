package com.example.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.system.entity.Category;
import org.apache.ibatis.annotations.Mapper;

/**
* @author 11368
* @description 针对表【category(商品分类表)】的数据库操作Mapper
* @createDate 2026-03-03 11:58:01
* @Entity generator.domain.Category
*/
@Mapper
public interface CategoryMapper extends BaseMapper<Category> {

}




