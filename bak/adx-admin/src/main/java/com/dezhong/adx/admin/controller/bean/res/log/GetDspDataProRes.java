package com.dezhong.adx.admin.controller.bean.res.log;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by szl on 2024/1/22 14:57.
 */
@Data
public class GetDspDataProRes {
    @ApiModelProperty("描述")
    private String desc;
    @ApiModelProperty("占比类型")
    private String proType;
    @ApiModelProperty("占比")
    private String proPortion;
    @ApiModelProperty("dsp广告位名称")
    private String dspSlotName;
}
