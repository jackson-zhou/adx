package com.dezhong.adx.admin.controller.bean.req.account.permission;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author zby
 * @date 2022-09-13 17:08:54
 */
@Data
public class UpdateAccountReq {

    @ApiModelProperty("账号编号必须传")
    private Long accountId;

    @ApiModelProperty("必须")
    private String password;


    @ApiModelProperty("角色ID集合")
    private List<Long> roleIdList;
}
