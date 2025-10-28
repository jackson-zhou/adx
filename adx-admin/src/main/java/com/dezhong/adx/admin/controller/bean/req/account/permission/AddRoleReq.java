package com.dezhong.adx.admin.controller.bean.req.account.permission;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author zby
 * @date 2022-09-13 17:08:54
 * 添加账号信息。
 */
@Data
public class AddRoleReq {

    @ApiModelProperty("角色名")
    private String roleName;

    @ApiModelProperty("角色类型，1:运营端,  2:DSP端,  3:渠道端")
    private Integer roleType;

    @ApiModelProperty("备注  选填 ")
    private String remark;

    @ApiModelProperty("角色权限 菜单ID集合")
    private List<Long> MenuIdList;
}
