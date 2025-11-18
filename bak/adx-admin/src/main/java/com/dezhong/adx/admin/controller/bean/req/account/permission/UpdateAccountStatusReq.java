package com.dezhong.adx.admin.controller.bean.req.account.permission;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author zby
 * @date 2022-09-13 17:08:54
 */
@Data
public class UpdateAccountStatusReq {

    @ApiModelProperty("账号编号必须传")
    private Long accountId;

    @ApiModelProperty("账号状态, 0-正常，1-禁用")
    private Long isEnable;
}
