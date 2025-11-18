package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.validation.constraints.NotBlank;

/**
 * @author zby  2022/8/11 12:28
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetApplicationDetailReportReq extends PageReq {

    @NotBlank(message = "开始时间不能为空")
    @ApiModelProperty(value = "开始时间 yyyyMMdd", required = true, dataType = "String")
    private String startTime;

    @NotBlank(message = "结束时间不能为空")
    @ApiModelProperty(value = "结束时间 yyyyMMdd", required = true, dataType = "String")
    private String endTime;

    @ApiModelProperty("显示类型 0 默认 1 按日 2按时")
    private Integer showType;

    @ApiModelProperty(value = "应用包名")
    private String appBundle;

    @ApiModelProperty(value = "渠道号")
    private String oppoChannel;

    @ApiModelProperty(value = "DSP ID")
    private Integer dspId;

    @ApiModelProperty(value = "MD5")
    private String md5;

    @JsonIgnore
    @ApiModelProperty("是否查当日")
    private Boolean isCurrentDay;

    @JsonIgnore
    @ApiModelProperty("是否测试环境")
    private Boolean isTest;

}
