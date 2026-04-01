package com.wang.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wang.common.utils.PageUtils;
import com.wang.product.entity.BrandEntity;

import java.util.Map;

/**
 * 品牌
 *
 * @author wanginvention
 * @email sunlightcs@gmail.com
 * @date 2026-04-01 15:23:29
 */
public interface BrandService extends IService<BrandEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

