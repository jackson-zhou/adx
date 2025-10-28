package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/8 19:38
 */
@Data
public class GetMediaCpdReportRes {
    @ApiModelProperty("广告位名称")
    private String slotName;
    @ApiModelProperty("广告位ID")
    private Integer slotId;
    @ApiModelProperty("预算ID")
    private Integer dspId;
    @ApiModelProperty("渠道ID")
    private Integer channelId;
    @ApiModelProperty("时间")
    private Integer timeHour;
    @ApiModelProperty("展示次数")
    private Integer uniShowSmt;
    @ApiModelProperty("下载开始次数")
    private Integer uniAdsSmt;
    @ApiModelProperty("下载完成")
    private Integer uniAdeSmt;
    @ApiModelProperty("安装次数")
    private Integer uniAieSmt;
    @ApiModelProperty("收入")
    private Double basePrice;
    @ApiModelProperty("下载单价")
    private Double receivePrice;
}
