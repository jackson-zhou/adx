package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2021/12/5 15:03
 */
@Data
public class DspSlotOneManageReq {
    @ApiModelProperty("可选 提供 广告位 编号")
    private Integer slotId;

    @ApiModelProperty("必须 提供 DSP 广告位编号")
    private Integer dspSlotId;

    @ApiModelProperty("可选 渠道 编号")
    private Integer channelId;

    @ApiModelProperty("可选 提供 Dsp 投放状态：0-启动，1-停止")
    private Integer deliveryStatus;
}
