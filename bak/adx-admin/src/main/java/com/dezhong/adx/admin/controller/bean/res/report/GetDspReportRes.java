package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigInteger;

/**
 * @author by cjf on 2021/09/01.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetDspReportRes extends BaseReportRes {

    @ApiModelProperty("dsp广告编号")
    private Integer dspSlotId;
    @ApiModelProperty("渠道编号")
    private Integer dspId;
    @ApiModelProperty("渠道名称")
    private String dspName;
    @ApiModelProperty("广告位名称")
    private String dspSlotName;
    @ApiModelProperty("广告位Code")
    private String dspSlotCode;
    @ApiModelProperty("广告位类型")
    private String slotType;

    @ApiModelProperty("DAU数")
    private BigInteger dauDspSlotReqSmt;
}
