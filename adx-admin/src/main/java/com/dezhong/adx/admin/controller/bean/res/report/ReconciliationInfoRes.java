package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Szl
 * @date 2022/3/18 17:31
 */
@Data
@Builder
public class ReconciliationInfoRes {
    @ApiModelProperty("年度")
    private Integer year;

    @ApiModelProperty("投放月份")
    private Integer month;

    @ApiModelProperty("投放开始日期")
    private String startTime;

    @ApiModelProperty("投放结束日期")
    private String endTime;

    @ApiModelProperty("投放类型")
    private String type;

    @ApiModelProperty("结算金额")
    private BigDecimal amount;

    @ApiModelProperty("备注")
    private String remark;
}
