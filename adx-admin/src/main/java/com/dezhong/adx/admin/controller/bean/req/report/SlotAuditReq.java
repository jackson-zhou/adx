package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/27 15:42
 */
@Data
public class SlotAuditReq {
    @ApiModelProperty("广告编号")
    private Integer slotId;

    @ApiModelProperty("审核状态 （0-通过 1-未通过 2-未审核）")
    private Integer isEnable;

    @ApiModelProperty("审核描述（备注）")
    private String audit;
}
