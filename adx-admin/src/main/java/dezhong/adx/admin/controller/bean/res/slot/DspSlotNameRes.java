package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2022-09-13 17:08:54  封装dau配置选择列表。
 */
@Data
public class DspSlotNameRes {
    @ApiModelProperty("dspSlot的dspSlotId")
    private Integer dspSlotId;

    @ApiModelProperty("dspSlot的dspSlotName")
    private String dspSlotName;

    @ApiModelProperty("dspId")
    private Integer dspId;

    @ApiModelProperty("广告位占用状态  0 未被占用(可以配置)  1 当前DAU占用(回显)  2 其他DAU占用(不可配置) ")
    private Integer status;
    @ApiModelProperty("dau共享比例。")
    private Integer dauProportion;
}
