package com.dezhong.adx.admin.controller.bean.res.link;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author by cjf on 2024/04/23.
 */
@Data
public class GetMonitorRes {
    @ApiModelProperty("投放链接编号")
    private Integer monitorId;
    @ApiModelProperty("渠道编号")
    private Integer channelId;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("平台：1-Android，2-IOS，3-Android+IOS，4-快应用")
    private Integer linkPlatform;
    @ApiModelProperty("DSP投放链接编号")
    private Integer linkId;
    @ApiModelProperty("DSP投放链接名称")
    private String linkName;
    @ApiModelProperty("dsp编号")
    private Integer dspId;
    @ApiModelProperty("dsp名称")
    private String dspName;
    @ApiModelProperty("名称")
    private String monitorName;
    @ApiModelProperty("展示监测链接")
    private String showUrl;
    @ApiModelProperty("点击监测链接")
    private String clkUrl;
    @ApiModelProperty("备注")
    private String remark;
    @ApiModelProperty("扩展参数")
    private String ext;
    @ApiModelProperty("创建时间")
    private String createTime;
    @ApiModelProperty("修改时间")
    private String updateTime;
    @ApiModelProperty("投放单价")
    private BigDecimal unitPrice;

}
