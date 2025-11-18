package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by szl on 2023/5/31 17:05.
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetReportRuleReq extends PageReq {
    @ApiModelProperty("（必填）按时显示：1，按天显示：2   注意：传1时时间格式为：2021100100，传2时时间格式为：20211001")
    private Integer showType;

    @ApiModelProperty("（必填）开始时间 格式 20211001")
    private Integer startTime;

    @ApiModelProperty("（必填）结束时间 格式 20211001")
    private Integer endTime;

    @ApiModelProperty("（可选）条件 渠道名称 需要Id")
    private Integer channelId;

    @ApiModelProperty("（可选）条件 广告位名称 需要Id")
    private Integer slotId;

    @ApiModelProperty("（可选）条件 提供 DSP编号")
    private Integer dspId;

    @ApiModelProperty("（可选）条件 提供 DSP广告位编号")
    private Integer dspSlotId;
}
