package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.validation.constraints.NotBlank;


/*
* CPD应用报表参数
*
* */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetCpdAppReportReq extends PageReq {
    @ApiModelProperty("预算 条件需 dspId")
    private Integer dspId;

    @ApiModelProperty("广告位 条件需 广告Id")
    private Integer dspSlotId;

    @ApiModelProperty("渠道 条件需 渠道Id")
    private Integer channelId;

    @ApiModelProperty("广告位 条件需 广告Id")
    private Integer slotId;

    @ApiModelProperty("应用名称或包名")
    private String appBundle;

    @NotBlank(message = "开始时间不能为空")
    @ApiModelProperty("开始时间")
    private String start;

    @NotBlank(message = "结束时间不能为空")
    @ApiModelProperty("结束时间")
    private String finish;

    @ApiModelProperty(value = "是否按日展示(1,是 2，否)")
    private Integer isDay;

    @ApiModelProperty(value = "是否按小时展示(1,是 2，否)")
    private Integer isHour;
}
