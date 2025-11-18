package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotNull;

/**
 * Created by Szl on 2021/10/14 11:18
 */
@Data
public class DeleteSlotFlowInfosReq {
    @ApiModelProperty("必须 提供广告流量配置编号")
    private Integer flowId;
    @ApiModelProperty("必须 提供 状态 0-启动 1-停用")
    private Integer state;
    @ApiModelProperty("必须 提供 广告编号")
    private Integer slotId;
}
