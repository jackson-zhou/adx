package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;

/**
 * @author Szl
 * @date 2022/3/18 12:08
 */
@Data
public class AddAutoClearReq {

    @ApiModelProperty("时间")
    private String reportDate;

    @ApiModelProperty("DSP ID")
    private Integer dspId;

    @ApiModelProperty("DSP 广告位ID")
    private Integer dspSlotId;

    @ApiModelProperty("展示数")
    private Integer showSmt;

    @ApiModelProperty("点击数")
    private Integer clkSmt;

    @ApiModelProperty("DSP广告位收入")
    private BigDecimal income;
}
