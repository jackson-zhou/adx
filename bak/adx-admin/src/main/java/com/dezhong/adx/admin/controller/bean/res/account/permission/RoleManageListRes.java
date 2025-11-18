package com.dezhong.adx.admin.controller.bean.res.account.permission;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @author by cjf on 2021/04/19.
 */
@Data
public class RoleManageListRes {
    @ApiModelProperty("角色编号")
    private Integer roleId;

    @ApiModelProperty("角色名")
    private String roleName;

    @ApiModelProperty("创建时间")
    private String createTime;

    @ApiModelProperty("角色类型，1:运营端,  2:DSP端,  3:渠道端")
    private Integer roleType;

    @ApiModelProperty("账号数量")
    private Integer accountNumber;

    @ApiModelProperty("角色状态 角色状态（0停用 1正常）")
    private Integer roleStatus;


}
