package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigInteger;

/**
 * @author by cjf on 2021/04/19.
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetChannelReportRes extends BaseReportRes {
    @ApiModelProperty("渠道编号")
    private Integer channelId;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("DSP编号")
    private Integer dspId;
    @ApiModelProperty("DSP名称")
    private String dspName;
    @ApiModelProperty("广告位名称")
    private String slotName;
    @ApiModelProperty("广告位ID")
    private String slotId;
    @ApiModelProperty("DSP广告位ID")
    private Integer dspSlotId;
    @ApiModelProperty("DSP广告位名称")
    private String dspSlotName;
    @ApiModelProperty("请求DAU")  // 取某个渠道广告位的 dau 个数
    private BigInteger dauSlotReqSmt;
}
