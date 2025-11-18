package com.dezhong.adx.admin.service.impl.account;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.controller.bean.req.account.permission.AddRoleReq;
import com.dezhong.adx.admin.controller.bean.req.account.permission.UpdateRoleStatusReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.dao.entity.SysMenu;
import com.dezhong.adx.admin.dao.entity.SysRole;
import com.dezhong.adx.admin.dao.entity.WebSysRoleMenu;
import com.dezhong.adx.admin.dao.mapper.SysMenuMapper;
import com.dezhong.adx.admin.dao.mapper.SysRoleMapper;
import com.dezhong.adx.admin.dao.mapper.WebSysRoleMenuMapper;
import com.dezhong.adx.admin.service.wrapper.account.SysMenuService;
import com.dezhong.adx.admin.service.wrapper.account.SysRoleService;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.DateUtil;
import com.dezhong.adx.admin.util.ServletUtil;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 角色信息表(SysRole)表服务实现类
 *
 * @author cjf
 * @since 2021-07-14 15:41:21
 */
@Service
@Slf4j
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole> implements SysRoleService {

    @Resource
    private SysRoleMapper sysRoleMapper;



    @Resource
    private TokenService tokenService;

    @Resource
    private WebSysRoleMenuMapper webSysRoleMenuMapper;



    @Override
    @Transactional
    public void updateStatus(UpdateRoleStatusReq req) {

        log.info("修改角色状态：{}"+ JSON.toJSONString(req));

        sysRoleMapper.update(null,new UpdateWrapper<SysRole>()
                .lambda().eq(SysRole::getRoleId,req.getRoleId())
                .set(SysRole::getRoleStatus,req.getRoleStatus()));
    }

    @Override
    @Transactional
    public void addRoleInfo(AddRoleReq req) {
        log.info("添加角色：{}"+ JSON.toJSONString(req));

        // 登录用户。
        LoginRes loginUser = tokenService.getAuthUser(ServletUtil.getRequest());

        try {
            // 封装角色信息
            SysRole sysRole = new SysRole();
            sysRole.setRoleName(req.getRoleName());
            sysRole.setRoleType(req.getRoleType());
            sysRole.setRemark(StringUtils.hasText(req.getRemark())? req.getRemark():"");
            // 默认的信息
            sysRole.setRoleStatus(1);
            sysRole.setRoleKey("");
            sysRole.setCreateBy(loginUser.getUser().getAccountId());
            sysRole.setUpdateBy(loginUser.getUser().getAccountId());
            sysRole.setCreateTime(new Date());
            sysRole.setUpdateTime(new Date());
            sysRoleMapper.insert(sysRole);
            // 添加角色菜单
            req.getMenuIdList().forEach(i->webSysRoleMenuMapper.insert(new WebSysRoleMenu(sysRole.getRoleId().longValue(),i)));
        } catch (Exception e) {
            throw new ServiceException("创建角色异常",e);
        }
    }
}
