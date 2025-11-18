package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2022/2/15 11:23
 */
@Data
public class FillTheStatisticalRes {
    @ApiModelProperty("渠道广告位编号")
    private Integer slotId;

    @ApiModelProperty("渠道广告位名称")
    private String slotName;

    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("渠道名称")
    private String channelName;
}
