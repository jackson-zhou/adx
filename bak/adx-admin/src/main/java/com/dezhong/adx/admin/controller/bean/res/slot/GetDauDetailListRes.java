package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigInteger;

/**
 * @author zby 2022-09-13 17:08:54
 */
@Data
public class GetDauDetailListRes {


    @ApiModelProperty("DSP广告位编号")
    private Integer dspSlotId;

    @ApiModelProperty("DSP广告位名称")
    private String dspSlotName;

    @ApiModelProperty("dau总请求数")  // 此DSP绑定的dsp广告位的dau请求数之和。
    private BigInteger dauDspSlotReqSmt;

    @ApiModelProperty("填充数")
    private BigInteger resSmt;
    @ApiModelProperty(value = "填充率")
    private Double fillingRate;


    @ApiModelProperty(value = "去重展示数")
    private BigInteger uniShowSmt;
    @ApiModelProperty("展示率")
    private Double showRat;


    @ApiModelProperty(value = "去重点击数")
    private BigInteger uniClkSmt;
    @ApiModelProperty(value = "点击率")
    private Double clickRate;

    @ApiModelProperty(value = "唤起数")
    private BigInteger dpSmt;
    @ApiModelProperty(value = "唤起率")
    private Double dpRate;

}
