package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Created by Szl on
 * @date 2021/11/9 20:28
 */
@Data
public class GetDspNameAndId {
    @ApiModelProperty("dsp编号")
    private Integer dspId;

    @ApiModelProperty("dsp名称")
    private String dspName;
}
