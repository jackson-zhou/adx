package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2024/05/17.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class SummaryReportCpaReq extends PageReq {

    @ApiModelProperty(value = "日期类型，0：时，1：日，2：月，3：年",required = true)
    private Integer dateType;
    @ApiModelProperty(value = "渠道编号")
    private Integer channelId;
    @ApiModelProperty(value = "dsp编号")
    private Integer dspId;
    @ApiModelProperty(value = "dsp 链接id")
    private Integer linkId;
    @ApiModelProperty(value = "渠道 链接")
    private Integer monitorId;
    @ApiModelProperty(value = "开始时间",required = true)
    private String startTime;
    @ApiModelProperty(value = "结束时间",required = true)
    private String endTime;

}
