package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/2/28 19:56
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PercentageInformationRes {
    @ApiModelProperty("百分比")
    private String percentageSum;

    @ApiModelProperty("操作者")
    private String operator;

    @ApiModelProperty("唯一标识")
    private String token;

    @ApiModelProperty("时间")
    private String operatorDate;
}
