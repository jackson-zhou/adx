package com.dezhong.adx.admin.controller.bean.req.account;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;

/**
 * @author by cjf on 2021/04/18.
 */
@Data
@ApiModel("登录请求")
public class LoginReq {
    @ApiModelProperty("账号")
    @NotBlank(message = "username 不允许为空")
    private String username;
    @ApiModelProperty("密码")
    @NotBlank(message = "password 不允许为空")
    private String password;
}
