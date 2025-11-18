package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Created by Szl on 2021/10/16 14:21
 * @author Hasee
 */
@Data
public class DeductionLedgerMReq {
    @ApiModelProperty("提供 被分成比例的 SlotId")
    private Integer slotId;

    @ApiModelProperty("原始收入")
    private BigDecimal expense;

    @ApiModelProperty("提供 分成比例")
    private BigDecimal percentage;

    @ApiModelProperty("提供 扣量比例")
    private BigDecimal deduction;

    @ApiModelProperty("提供 扣量数据的时间")
    private Integer reportDate;
}
