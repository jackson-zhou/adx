package com.dezhong.adx.admin.service.wrapper.account;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.res.account.RouterRes;
import com.dezhong.adx.admin.controller.bean.res.account.permission.MenuListRes;
import com.dezhong.adx.admin.dao.entity.SysMenu;

import java.util.List;

/**
 * 菜单权限表(SysMenu)表服务接口
 *
 * @author cjf
 * @since 2021-07-14 15:40:12
 */
public interface SysMenuService extends IService<SysMenu> {

    /**
     * 根据用户ID查询菜单树信息
     *
     * @param accountId 用户ID
     * @return 菜单列表
     */
    List<SysMenu> selectMenuTreeByAccountId(Integer accountId);


    /**
     * 查询菜单列表。
     * @return
     */
    List<MenuListRes> selectMenuTree(Integer roleId);


    /**
     * 构建前端路由所需要的菜单
     *
     * @param menus 菜单列表
     * @return 路由列表
     */
    List<RouterRes> buildMenus(List<SysMenu> menus);
}
