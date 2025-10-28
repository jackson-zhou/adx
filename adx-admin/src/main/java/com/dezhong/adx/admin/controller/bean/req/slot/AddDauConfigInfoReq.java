package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by szl on 2024/2/26 18:47.
 */
@Data
public class AddDauConfigInfoReq {
    @ApiModelProperty("DSP广告位id")
    private Integer dspSlotId;
    @ApiModelProperty(value = "共享dau数量比例如：10 = 10% 、99 = 99% 为空则默认传 0，若取消勾选或删除则不传", required = true)
    private Integer dauProportion;
}
