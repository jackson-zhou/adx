package com.dezhong.adx.admin.controller.bean.res.user;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2022/1/5 19:16
 */
@Data
public class UserRes {
    @ApiModelProperty("令牌")
    private String token;

    @ApiModelProperty("用户名")
    private String userName;

    @ApiModelProperty("账号类型，0表示内部账户(如技术人员、运营等)，1外部账户（如渠道）,2表示外部账户(如DSP)")
    private Integer accountType;

}
