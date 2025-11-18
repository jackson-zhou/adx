package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/29 16:17
 */
@Data
public class DownSlotPlanListReq {
    @ApiModelProperty("输入 计划名称或编号 模糊查询")
    private String searchKey;

    @ApiModelProperty("计划状态 (0-暂停 1-开启 2-删除 3-所有未删除计划)")
    private Integer state;

    @ApiModelProperty("时间段查询 提供 开始查询时间 开始：202110 ")
    private Integer startTime;

    @ApiModelProperty("时间端查询 提供 结束查询时间 结束：202201")
    private Integer endTime;
}
