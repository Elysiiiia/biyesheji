package com.example.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.system.domain.Category;
import com.example.system.mapper.CategoryMapper;
import com.example.system.service.CategoryService;

import org.springframework.stereotype.Service;

/**
* @author 11368
* @description 针对表【category(商品分类表)】的数据库操作Service实现
* @createDate 2026-03-03 11:58:01
*/
@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category>
    implements CategoryService {

}




