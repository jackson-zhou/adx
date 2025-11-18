package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2021/08/06.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetChannelReportTimePeriodReq extends PageReq {

    @ApiModelProperty("开始时间 yyyyMMdd")
    private String startTime;
    @ApiModelProperty("结束时间 yyyyMMdd")
    private String endTime;
}
