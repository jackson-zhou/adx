package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Created by Szl on
 * @date 2021/11/18 10:48
 */
@Data
public class GetDspBudget {
    @ApiModelProperty("预算编号")
    private Integer budgetId;

    @ApiModelProperty("预算名称")
    private String budgetName;
}
