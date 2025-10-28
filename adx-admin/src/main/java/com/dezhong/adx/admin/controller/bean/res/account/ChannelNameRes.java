package com.dezhong.adx.admin.controller.bean.res.account;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by cjf on 2021/04/19.
 */
@Data
public class ChannelNameRes {

    @ApiModelProperty("渠道编号")
    private Integer channelId;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("渠道类型，1：cpm 2: cpd 3:通用")
    private Integer channelType;
}
