package com.dezhong.adx.admin.controller.bean.req.report;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Created by Szl on 2021/10/16 13:57
 */
@Data
public class DeductionLedgerReq {
    @ApiModelProperty("必须 提供 报表主键")
    private Integer reportId;

    @ApiModelProperty("必须 提供 原始收入")
    private BigDecimal incomeExpected;

    @ApiModelProperty("必须 提供 分成比例")
    private BigDecimal percentage;

    @ApiModelProperty("必须 提供 扣量比例")
    private BigDecimal deduction;

    @JSONField(serialize = false)
    private String setShowName;

    @JSONField(serialize = false)
    private String setShowTime;
}
