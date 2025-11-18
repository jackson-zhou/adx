package com.dezhong.adx.admin.controller.bean.req.account;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;

/**
 * @author Szl
 * @date 2022/3/23 18:05
 */
@Data
public class UpdatePasswordReq {
    @ApiModelProperty("必须 提供旧密码")
    private String password;

    @ApiModelProperty("必须 提供新密码")
    private String newPassword;
}
