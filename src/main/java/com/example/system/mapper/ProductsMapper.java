package com.example.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.system.domain.Products;
import org.apache.ibatis.annotations.Mapper;

/**
* @author 11368
* @description 针对表【products(用户信息表)】的数据库操作Mapper
* @createDate 2026-03-03 11:58:06
* @Entity generator.domain.Products
*/
@Mapper
public interface ProductsMapper extends BaseMapper<Products> {

}




