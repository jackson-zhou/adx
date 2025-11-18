package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Created by Szl on 2021/10/21 14:25
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetDetailListReq extends PageReq {
    @ApiModelProperty("渠道名称 提供渠道id")
    private Integer channelId;

    @ApiModelProperty("广告位名称 提供广告id")
    private Integer slotId;

    @ApiModelProperty("DSP名称 提供DSPid")
    private Integer dspId;

    @ApiModelProperty("DSP广告位名称 提供DSP广告位编号")
    private Integer dspSlotId;

    @ApiModelProperty("提供 对账状态（0-已对账，1-未对张）")
    private Integer isRight;

    @ApiModelProperty("提供 广告样式1-横幅（banner）2-开屏（splashscreen）3-插屏（interstitial）4-原生（native）5-视频（video）")
    private Integer slotTypeId;

    @ApiModelProperty("结算方式(1:CPM,2:CPD,3:CPC)")
    private Integer settleWay;

    @ApiModelProperty("开始查询时间 格式：202110")
    private Integer startTime;

    @ApiModelProperty("结束查询时间 格式：202111")
    private Integer endTime;

    @ApiModelProperty("提供 所包含的预算类型")
    private Integer budget;

    @ApiModelProperty("dsp广告位标签")
    private String tag;
}
