package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Created by Szl on
 * @date 2021/11/17 15:24
 */
@Data
public class ReviseAppStateReq {
    @ApiModelProperty("提供 应用编号")
    private String appId;

    @ApiModelProperty("提供 状态,0-启用，1-禁用, 2-未审核")
    private Integer isEnable;

    @ApiModelProperty("审核不通过原因描述")
    private String auditDesc;
}
