package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/31 12:00
 */
@Data
public class SlotPlanMediaRes {
    @ApiModelProperty("以匹配媒体的广告编号")
    private Integer slotId;
    @ApiModelProperty("已匹配媒体编号")
    private Integer dspSlotIdWsd;
    @ApiModelProperty("已配置媒体")
    private String dspSlotName;
}
