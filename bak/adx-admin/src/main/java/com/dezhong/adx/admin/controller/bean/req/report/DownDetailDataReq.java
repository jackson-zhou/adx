package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/20 12:02
 */
@Data
public class DownDetailDataReq {
    @ApiModelProperty("唯一Id，可不传")
    private String reportId;

    @ApiModelProperty("渠道名称 提供Id")
    private Integer channelId;

    @ApiModelProperty("提供 广告位名称")
    private Integer slotId;

    @ApiModelProperty("提供 对账状态（0-已对账，1-未对张）")
    private Integer isRight;

    @ApiModelProperty("提供 预算id")
    private Integer dspId;

    @ApiModelProperty("提供 预算广告id")
    private Integer dspSlotId;

    @ApiModelProperty("提供 广告样式1-横幅（banner）2-开屏（splashscreen）3-插屏（interstitial）4-原生（native）5-视频（video）")
    private Integer slotTypeId;

    @ApiModelProperty("结算方式(1:CPM,2:CPD,3:CPC)")
    private Integer settleWay;

    @ApiModelProperty("开始时间 格式 20211001")
    private Integer startTime;

    @ApiModelProperty("结束时间 格式 20211001")
    private Integer endTime;

    @ApiModelProperty("所属上游预算")
    private Integer budget;
}
