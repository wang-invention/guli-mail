package com.wang.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wang.common.utils.PageUtils;
import com.wang.product.entity.UndoLogEntity;

import java.util.Map;

/**
 * 
 *
 * @author wanginvention
 * @email sunlightcs@gmail.com
 * @date 2026-04-01 15:23:28
 */
public interface UndoLogService extends IService<UndoLogEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

