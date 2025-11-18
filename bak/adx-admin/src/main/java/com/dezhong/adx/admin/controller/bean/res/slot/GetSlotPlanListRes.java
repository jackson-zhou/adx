package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/29 9:56
 */
@Data
public class GetSlotPlanListRes {
    @ApiModelProperty("计划编号")
    private Integer planId;

    @ApiModelProperty("计划名称")
    private String planName;

    @ApiModelProperty("预算量级")
    private Integer dailyWeight;

    @ApiModelProperty("开始投放时间")
    private String startTime;

    @ApiModelProperty("结束投放时间")
    private String endTime;

    @ApiModelProperty("投放时段")
    private String putTime;

    @ApiModelProperty("创建时间")
    private String createTime;

    @ApiModelProperty("请求数")
    private Integer reqSmt;

    @ApiModelProperty("返回数（填充数）")
    private Integer resSmt;

    @ApiModelProperty("展示数")
    private Integer showSmt;

    @ApiModelProperty("点击数")
    private Integer clkSmt;

    @ApiModelProperty("点击率")
    private Double clkSmtRate;

    @ApiModelProperty("唤醒数")
    private Integer dpSmt;

    @ApiModelProperty("唤醒率")
    private Double dpSmtRate;

    @ApiModelProperty("状态")
    private Integer state;

}