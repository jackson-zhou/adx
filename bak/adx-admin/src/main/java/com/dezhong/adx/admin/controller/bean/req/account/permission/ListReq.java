package com.dezhong.adx.admin.controller.bean.req.account.permission;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @author zby
 * @date 2022-09-13 17:08:54
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ListReq  extends PageReq {

    @ApiModelProperty("账号或账号名")
    private String searchKey;

    @ApiModelProperty("角色ID")
    private Integer roleId;
}
