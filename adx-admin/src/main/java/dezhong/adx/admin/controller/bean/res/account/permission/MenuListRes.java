package com.dezhong.adx.admin.controller.bean.res.account.permission;

import com.dezhong.adx.admin.dao.entity.SysMenu;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author by cjf on 2021/04/19.
 */
@Data
public class MenuListRes {
    @ApiModelProperty("菜单ID")
    private Integer menuId;

    @ApiModelProperty("菜单名称")
    private String menuName;

    @ApiModelProperty("父菜单ID")
    private Integer parentId;

    private List<MenuListRes> children = new ArrayList<>();
}
