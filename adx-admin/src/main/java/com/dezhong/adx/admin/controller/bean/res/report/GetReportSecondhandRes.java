package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2022/08/11 21:56
 */
@Data
public class GetReportSecondhandRes {
    @ApiModelProperty("唯一Id")
    private Integer secondHandId;

    @ApiModelProperty("日期 时间")
    private Integer timeHour;

    @ApiModelProperty("渠道Id")
    private Integer channelId;

    @ApiModelProperty("渠道名称")
    private String channelName;

    @ApiModelProperty("渠道广告位Id")
    private Integer slotId;

    @ApiModelProperty("渠道广告位名称")
    private String slotName;

    @ApiModelProperty("预算Id")
    private Integer dspId;

    @ApiModelProperty("预算广告位Id")
    private String dspSlotId;

    @ApiModelProperty("秒针过滤总数")
    private Integer numberFilters;

    @ApiModelProperty("请求总量")
    private Integer reqTotal;

    @ApiModelProperty("接口调用总量")
    private Integer interfaceTotal;

    @ApiModelProperty("过滤百分比")
    private String filterPercentage;
}
