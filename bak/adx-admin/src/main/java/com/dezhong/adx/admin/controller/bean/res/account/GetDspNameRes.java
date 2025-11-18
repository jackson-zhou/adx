package com.dezhong.adx.admin.controller.bean.res.account;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/12 18:10
 */
@Data
public class GetDspNameRes {
    @ApiModelProperty("DSP编号")
    private Integer dspId;
    @ApiModelProperty("DSP名称")
    private String dspName;
}
