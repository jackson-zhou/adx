package com.dezhong.adx.admin.controller.bean.req.account.permission;

import io.swagger.annotations.ApiModelProperty;
import io.swagger.models.auth.In;
import lombok.Data;

/**
 * @author zby
 * @date 2022-09-13 17:08:54
 */
@Data
public class UpdateRoleStatusReq {

    @ApiModelProperty("角色编号必须传")
    private Integer  roleId;

    @ApiModelProperty("角色状态 角色状态（0停用 1正常）")
    private Integer roleStatus;
}