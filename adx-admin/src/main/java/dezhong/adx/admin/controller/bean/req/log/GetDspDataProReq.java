package com.dezhong.adx.admin.controller.bean.req.log;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;

/**
 * @author by szl on 2024/1/22 15:13.
 */
@Data
public class GetDspDataProReq {
    @NotBlank(message = "开始时间不能为空")
    @ApiModelProperty(value = "开始时间",required = true, dataType = "String")
    private Integer startTime;

    @NotBlank(message = "结束时间不能为空")
    @ApiModelProperty(value = "结束时间",required = true, dataType = "String")
    private Integer endTime;
    @ApiModelProperty("dspId")
    private Integer dspId;
    @ApiModelProperty("dsp广告位Id")
    private Integer dspSlotId;
    @NotBlank(message = "占比类型不得为空")
    @ApiModelProperty(value = "占比类型 1、标题 2、域名、3、均价", required = true, dataType = "Integer")
    private Integer proType;

}
