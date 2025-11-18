package com.dezhong.adx.admin.controller.bean.res.account.permission;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @author by cjf on 2021/04/19.
 */
@Data
public class AdminCountListRes {

    @ApiModelProperty("账号编号")
    private Integer accountId;

    @ApiModelProperty("账号")
    private String account;

    @ApiModelProperty("角色名称")
    private String roleName;

    @ApiModelProperty("创建时间")
    private String createTime;

    @ApiModelProperty("账号状态, 0-正常，1-禁用")
    private Integer isEnable;

}
