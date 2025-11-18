package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotNull;

/**
 * Created by Szl on 2021/10/27 18:44
 */
@Data
public class DownDetailCFReq {

    @ApiModelProperty("必须提供下载的对应 日期")
    @NotNull(message = "日期不能为空")
    private Integer reportDate;

    @ApiModelProperty("后必须提供下载的对应 渠道编号，媒体端无需提供")
    @NotNull(message = "渠道编号不能为空")
    private Integer channelId;
}
