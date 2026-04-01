package com.wang.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wang.common.utils.PageUtils;
import com.wang.order.entity.OrderEntity;

import java.util.Map;

/**
 * 订单
 *
 * @author wanginvention
 * @email sunlightcs@gmail.com
 * @date 2026-04-01 19:57:46
 */
public interface OrderService extends IService<OrderEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

