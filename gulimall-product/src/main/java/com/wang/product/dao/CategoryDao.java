package com.wang.product.dao;

import com.wang.product.entity.CategoryEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品三级分类
 * 
 * @author wanginvention
 * @email sunlightcs@gmail.com
 * @date 2026-04-01 15:23:29
 */
@Mapper
public interface CategoryDao extends BaseMapper<CategoryEntity> {
	
}
