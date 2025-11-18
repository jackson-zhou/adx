package com.dezhong.adx.admin.dao.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.admin.controller.bean.res.account.permission.RoleManageListRes;
import com.dezhong.adx.admin.dao.entity.SysUserRole;

/**
 * 用户和角色关联表(SysUserRole)表数据库访问层
 *
 * @author Szl
 * @since 2021-12-01 17:47:00
 */
public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {

    List<RoleManageListRes> roleManagementList();
}

