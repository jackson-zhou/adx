package com.dezhong.adx.admin.service.wrapper.account;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.account.permission.UpdateRoleReq;
import com.dezhong.adx.admin.controller.bean.res.account.permission.RoleManageListRes;
import com.dezhong.adx.admin.dao.entity.SysUserRole;

import java.util.List;

/**
 * 用户和角色关联表(SysUserRole)表服务接口
 *
 * @author Szl
 * @since 2021-12-01 17:47:00
 */
public interface SysUserRoleService extends IService<SysUserRole> {

    /**
     * 查询角色管理列表。
     * @return
     */
    List<RoleManageListRes> roleManagementList();

    /**
     * 修改角色菜单信息
     * @param req
     */
    void updateRole(UpdateRoleReq req);
}

