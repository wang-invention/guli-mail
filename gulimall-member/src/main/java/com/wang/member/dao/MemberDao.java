package com.wang.member.dao;

import com.wang.member.entity.MemberEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 会员
 * 
 * @author wanginvention
 * @email sunlightcs@gmail.com
 * @date 2026-04-01 19:53:38
 */
@Mapper
public interface MemberDao extends BaseMapper<MemberEntity> {
	
}
