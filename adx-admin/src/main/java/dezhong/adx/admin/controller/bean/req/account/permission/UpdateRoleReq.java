package com.dezhong.adx.admin.controller.bean.req.account.permission;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author zby
 * @date 2022-09-13 17:08:54
 */
@Data
public class UpdateRoleReq {


    @ApiModelProperty("角色ID")
    private Long roleId;

    @ApiModelProperty("角色名称")
    private String roleName;

    @ApiModelProperty("角色权限 菜单ID集合")
    private List<Long> MenuIdList;
}
