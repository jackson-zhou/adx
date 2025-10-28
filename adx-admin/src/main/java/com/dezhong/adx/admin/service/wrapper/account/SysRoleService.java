package com.dezhong.adx.admin.service.wrapper.account;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.account.permission.AddRoleReq;
import com.dezhong.adx.admin.controller.bean.req.account.permission.UpdateRoleStatusReq;
import com.dezhong.adx.admin.dao.entity.SysRole;

/**
 * 角色信息表(SysRole)表服务接口
 *
 * @author cjf
 * @since 2021-07-14 15:41:21
 */
public interface SysRoleService extends IService<SysRole> {

    /**
     * 修改角色状态
     * @param req
     */
    void updateStatus(UpdateRoleStatusReq req);

    void addRoleInfo(AddRoleReq req);
}
