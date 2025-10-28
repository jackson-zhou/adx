package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/12 18:27
 */
@Data
public class GetDpsSlotNameRes {
    @ApiModelProperty("dspSlot的dspSlotId")
    private Integer dspSlotId;

    @ApiModelProperty("dspSlot的dspSlotName")
    private String dspSlotName;

    @ApiModelProperty("dspId")
    private Integer dspId;
}
