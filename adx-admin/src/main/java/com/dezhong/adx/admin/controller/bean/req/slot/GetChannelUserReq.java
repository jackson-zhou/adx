package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Created by Szl on 2021/9/26 18:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetChannelUserReq  extends PageReq {
    @ApiModelProperty(value = "开始时间")
    private String startTime;

    @ApiModelProperty(value = "结束时间")
    private String endTime;

    @ApiModelProperty("渠道ID")
    private Integer channelId;

    @ApiModelProperty("渠道状态 0禁用/1正常")
    private Integer isEnable;

    @ApiModelProperty("公司名称")
    private String companyName;

}
