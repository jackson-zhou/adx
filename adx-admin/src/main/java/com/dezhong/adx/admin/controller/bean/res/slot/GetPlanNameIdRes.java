package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/11/1 15:45
 */
@Data
public class GetPlanNameIdRes {
    @ApiModelProperty("广告计划编号")
    private Integer planId;

    @ApiModelProperty("广告计划名称")
    private String planName;
}
