package com.wang.ware.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wang.common.utils.PageUtils;
import com.wang.ware.entity.UndoLogEntity;

import java.util.Map;

/**
 * 
 *
 * @author wanginvention
 * @email sunlightcs@gmail.com
 * @date 2026-04-01 20:02:46
 */
public interface UndoLogService extends IService<UndoLogEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

