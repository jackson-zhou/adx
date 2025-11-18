package com.dezhong.adx.admin.service.impl.account;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.controller.bean.req.account.permission.UpdateRoleReq;
import com.dezhong.adx.admin.controller.bean.res.account.permission.RoleManageListRes;
import com.dezhong.adx.admin.dao.entity.SysRole;
import com.dezhong.adx.admin.dao.entity.SysUserRole;
import com.dezhong.adx.admin.dao.entity.WebSysRoleMenu;
import com.dezhong.adx.admin.dao.mapper.SysRoleMapper;
import com.dezhong.adx.admin.dao.mapper.SysUserRoleMapper;
import com.dezhong.adx.admin.dao.mapper.WebSysRoleMenuMapper;
import com.dezhong.adx.admin.service.wrapper.account.SysUserRoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 用户和角色关联表(SysUserRole)表服务实现类
 *
 * @author Szl
 * @since 2021-12-01 17:47:00
 */
@Service
@Slf4j
public class SysUserRoleServiceImpl extends ServiceImpl<SysUserRoleMapper, SysUserRole> implements SysUserRoleService {

    @Resource
    private SysUserRoleMapper sysUserRoleMapper;

    @Resource
    private SysRoleMapper sysRoleMapper;


    @Resource
    private WebSysRoleMenuMapper webSysRoleMenuMapper;



    @Override
    public List<RoleManageListRes> roleManagementList() {
        List<RoleManageListRes> list =  sysUserRoleMapper.roleManagementList();
        return list;
    }

    @Override
    @Transactional
    public void updateRole(UpdateRoleReq req) {

        log.info("修改角色菜单菜单信息req{}", JSONObject.toJSONString(req));

        // 修改角色名称修改角色类型。
        sysRoleMapper.update(null,new UpdateWrapper<SysRole>()
                .lambda().eq(SysRole::getRoleId,req.getRoleId())
                .set(SysRole::getRoleName,req.getRoleName()));
        // 修改角色关联的菜单信息。(先删除 后添加)
        webSysRoleMenuMapper.delete(new UpdateWrapper<WebSysRoleMenu>().lambda()
                .eq(WebSysRoleMenu::getRoleId,req.getRoleId()));
        req.getMenuIdList().forEach(i->webSysRoleMenuMapper.insert(new WebSysRoleMenu(req.getRoleId(),i)));
    }
}

