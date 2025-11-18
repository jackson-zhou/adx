package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.validation.constraints.NotBlank;

/**
 * @author Szl
 * @date 2022/3/21 11:21
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetMediaReportCollectListReq extends PageReq {
    @NotBlank(message = "开始时间不能为空")
    @ApiModelProperty(value = "开始时间到月份 202203",required = true, dataType = "String")
    private String startTime;

    @NotBlank(message = "结束时间不能为空到月份 202204")
    @ApiModelProperty(value = "结束时间",required = true, dataType = "String")
    private String endTime;

    @ApiModelProperty("计费方式 1 CPM  2 CPD  3 CPA 为空查询全部")
    private Integer settleWay;
}
