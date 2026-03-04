package com.example.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.system.domain.Products;
import com.example.system.mapper.ProductsMapper;
import com.example.system.service.ProductsService;
import org.springframework.stereotype.Service;

/**
* @author 11368
* @description 针对表【products(用户信息表)】的数据库操作Service实现
* @createDate 2026-03-03 11:58:06
*/
@Service
public class ProductsServiceImpl extends ServiceImpl<ProductsMapper, Products>
    implements ProductsService {

}




