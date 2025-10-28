package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/12 21:26
 */
@Data
public class SlotFlowSetRes {
    @ApiModelProperty("预算名称")
    private String dspSlotName;
    @ApiModelProperty("预算流量")
    private Integer flowSize;
    @ApiModelProperty("投放状态 0-启动 1-停止")
    private Integer deliveryStatus;
    @ApiModelProperty("开始投放时间")
    private String startTime;
    @ApiModelProperty("结束投放时间")
    private String endTime;
    @ApiModelProperty("最后操作者")
    private String handlers;
}
