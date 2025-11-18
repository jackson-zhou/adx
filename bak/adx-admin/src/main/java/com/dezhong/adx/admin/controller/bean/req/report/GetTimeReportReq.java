package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Created by Szl on 2021/9/28 14:08
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class GetTimeReportReq extends PageReq {
    @ApiModelProperty(value = "日期类型，0：时，1：日，2：月，3：年",required = true)
    private Integer dateType;
    @ApiModelProperty(value = "DSP 编号")
    private Integer dspId;
    @ApiModelProperty(value = "渠道编号")
    private Integer channelId;
    @ApiModelProperty(value = "开始时间",required = true)
    private String startTime;
    @ApiModelProperty(value = "结束时间",required = true)
    private String endTime;
    @ApiModelProperty(value = "广告位编号")
    private Integer slotId;
    @ApiModelProperty(value = "所属上游预算")
    private String budget;
    @ApiModelProperty(value = "广告类型")
    private String slotTypeId;

    @ApiModelProperty("备注信息")
    private String remark;


    @ApiModelProperty("标签")
    private String tag;
    @ApiModelProperty("DSP广告位设备类型 1- Android  2 - ios  3 - 鸿蒙  4-其他")
    private Integer appType;

}
