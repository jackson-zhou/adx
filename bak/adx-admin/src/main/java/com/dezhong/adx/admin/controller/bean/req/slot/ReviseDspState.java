package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2021/12/9 18:03
 */
@Data
public class ReviseDspState {
    @ApiModelProperty("dsp广告编号")
    private Integer dspSlotId;

    @ApiModelProperty("状态 ：0-启动 1-暂停")
    private Integer isEnable;
}
