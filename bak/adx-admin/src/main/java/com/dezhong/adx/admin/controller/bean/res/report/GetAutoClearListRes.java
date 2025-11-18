package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2021/10/08.
 */
@Data
public class GetAutoClearListRes {
    @ApiModelProperty("结算时间")
    private String reportDate;
    @ApiModelProperty("DSP ID")
    private Integer dspId;
    @ApiModelProperty("DSP 广告位ID")
    private Integer dspSlotId;

    @ApiModelProperty("DSP 名称")
    private String dspName;
    @ApiModelProperty("DSP 广告位名称")
    private String dspSlotName;

    @ApiModelProperty("展示数")
    private Integer showSmt;
    @ApiModelProperty("点击数")
    private Integer clkSmt;
    @ApiModelProperty("DSP广告位收入")
    private Long income;
    @ApiModelProperty("创建时间")
    private String createTime;
    @ApiModelProperty("最后操作人")
    private String handlers;
    @ApiModelProperty("最后更新时间")
    private Integer updateTime;
    @ApiModelProperty("收入ecpm")
    private String ecpm;
}
