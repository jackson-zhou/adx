package com.dezhong.adx.admin.controller.bean.req.account.permission;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author zby
 * @date 2022-09-13 17:08:54
 * 添加账号信息。
 */
@Data
public class AddAccountReq{
    @ApiModelProperty("账号  必填")
    private String account;

    @ApiModelProperty("账号名称 必填")
    private String accountName;

    @ApiModelProperty("密码 必填")
    private String password;

    @ApiModelProperty("邮箱 选填")
    private String mailbox;

    @ApiModelProperty("角色ID集合 选择至少一个")
    private List<Long> roleIdList;

}
