package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/20 16:35
 */
@Data
public class GetSlotFlowList {
    @ApiModelProperty("编号")
    private Integer slotId;
    @ApiModelProperty("流量值")
    private Integer flowSize;
    @ApiModelProperty("已匹配媒体")
    private String slotName;
    @ApiModelProperty("启停状态")
    private Integer deliveryStatus;
}
