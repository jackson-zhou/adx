package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/27 14:21
 */
@Data
public class SynchronizeReq {
    @ApiModelProperty("日期")
    private Integer reportDate;

    @ApiModelProperty("广告编号")
    private Integer slotId;

    @ApiModelProperty("渠道编号")
    private Integer channelId;
}
