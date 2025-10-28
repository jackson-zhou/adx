package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by cjf on 2021/04/19.
 */
@Data
public class SlotDspNameRes {

    @ApiModelProperty("dsp广告位编号")
    private Integer dspSlotId;
    @ApiModelProperty("dsp广告位名称")
    private String dspSlotName;
    @ApiModelProperty("DSP广告code")
    private String dspSlotCode;
}
