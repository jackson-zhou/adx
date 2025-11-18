package com.dezhong.adx.admin.controller.bean.req.contract;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.validation.constraints.NotBlank;

/**
 * @author Szl Create on 2022/08/19 12:17
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetContractReq extends PageReq {
    @ApiModelProperty("合同主体，公司简称，签订单位 搜索条件")
    private String searchKey;

    @ApiModelProperty("上下游类型 1：上游。2：下游")
    private Integer contractor;

    @ApiModelProperty("合作类型：1:CPM,2:CPD,3:CPA")
    private Integer contractType;

    @NotBlank(message = "开始时间不能为空")
    @ApiModelProperty(value = "开始时间",required = true, dataType = "String")
    private Integer startTime;

    @NotBlank(message = "结束时间不能为空")
    @ApiModelProperty(value = "结束时间",required = true, dataType = "String")
    private Integer endTime;
//
//    @ApiModelProperty("描述模糊搜索")
//    private String describe;
}
