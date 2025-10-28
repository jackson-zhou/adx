package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Created by Szl on 2021/10/8 14:44
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetCpdReportReq extends PageReq {
    @ApiModelProperty("预算 条件需 dspId")
    private Integer dspId;

    @ApiModelProperty("预算广告位Id")
    private Integer dspSlotId;

    @ApiModelProperty("渠道 条件需 渠道Id")
    private Integer channelId;

    @ApiModelProperty("广告位 条件需 广告Id")
    private Integer slotId;

    @ApiModelProperty("开始时间")
    private String start;

    @ApiModelProperty("结束时间")
    private String finish;

    @ApiModelProperty("1.时，2.日,3.月,4.年")
    private Integer isTime;

    @ApiModelProperty(value = "广告类型")
    private String slotTypeId;

    @ApiModelProperty("备注信息")
    private String remark;
}
