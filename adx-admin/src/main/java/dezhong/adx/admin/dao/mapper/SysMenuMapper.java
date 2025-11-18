package com.dezhong.adx.admin.dao.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.admin.controller.bean.res.account.permission.MenuListRes;
import com.dezhong.adx.admin.dao.entity.SysMenu;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 菜单权限表(SysMenu)表数据库访问层
 *
 * @author cjf
 * @since 2021-07-14 15:40:10
 */
public interface SysMenuMapper extends BaseMapper<SysMenu> {

    List<SysMenu> selectMenuTreeByAccountId(@Param("accountId") Integer accountId);

    // 查询菜单。
    List<MenuListRes> selectMenu(@Param("roleId")Integer roleId);
}
