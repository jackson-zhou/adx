package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * Created by Szl on 2021/10/16 15:34
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class IsShowLedgerReq {
    @ApiModelProperty("必须 提供 时间")
    private Integer reportDate;

    @ApiModelProperty("必须 提供 slotId ")
    private Integer slotId;

    @ApiModelProperty("必须 提供 dspSlotId")
    private Integer dspSlotId;

    @ApiModelProperty("必须 提供 报表编号")
    private Integer reportId;

    @ApiModelProperty("必须 提供 渠道编号")
    private Integer channelId;

    @ApiModelProperty("应用编号")
    private Integer appId;

    @ApiModelProperty("dsp编号")
    private Integer dspId;

    @ApiModelProperty("必须 提供 是否显示广告 0-否 1-是")
    private Integer isShow;

    @ApiModelProperty("必须 提供 唯一数")
    private String token;
}
