package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/9 13:21
 */
@Data
public class UpdatesAppInfoReq {
    @ApiModelProperty("批量审核Id或单个ID 格式：2021，2022，2023，")
    private String appIds;
    @ApiModelProperty("审核：0.正常，2.禁用")
    private Integer isEnable;
    @ApiModelProperty("审核不通过原因")
    private String auditDesc;
}
