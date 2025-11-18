package com.dezhong.adx.admin.controller.bean.req.link;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;


@Data
public class AddMonitorReq {
    @ApiModelProperty("渠道编号")
    private Integer channelId;
    @ApiModelProperty("DSP编号")
    private Integer dspId;
    @ApiModelProperty("DSP投放链接编号")
    private Integer linkId;
    @ApiModelProperty("名称")
    private String monitorName;
    @ApiModelProperty("备注")
    private String remark;
    @ApiModelProperty("扩展参数")
    private String ext;
    @ApiModelProperty("投放单价")
    private BigDecimal unitPrice;

}








