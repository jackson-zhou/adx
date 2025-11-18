package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/9/29 10:59
 */
@Data
public class SlotBudgetRes {
    /**
     * 查询广告预算类型
     */
    @ApiModelProperty("广告预算编号")
    private Integer budgetId;

    @ApiModelProperty("广告预算名称")
    private String budgetName;
}
