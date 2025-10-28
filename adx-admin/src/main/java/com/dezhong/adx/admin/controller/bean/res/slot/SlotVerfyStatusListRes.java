package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Created by Szl on
 * @date 2021/11/16 19:17
 */
@Data
public class SlotVerfyStatusListRes {
    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("渠道名称")
    private String channelName;

    @ApiModelProperty("审核状态")
    private Integer channelVerifyStatus;

    @ApiModelProperty("审核未通过原因描述")
    private String verifyMsg;

    @ApiModelProperty("最后的审核时间")
    private String lastUpdateTime;
}
