package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Created by Szl on 2021/10/8 19:44
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetMediaCpdReportReq extends PageReq {
    @ApiModelProperty("预算 条件需 预算类型")
    private String budget;

    @ApiModelProperty("渠道 条件需 渠道Id")
    private Integer channelId;

    @ApiModelProperty("广告位 条件需 广告Id")
    private Integer slotId;

    @ApiModelProperty("开始时间")
    private String start;

    @ApiModelProperty("结束时间")
    private String finish;

    @ApiModelProperty("默认按天,1-月,2-年")
    private Integer isTime;
}
