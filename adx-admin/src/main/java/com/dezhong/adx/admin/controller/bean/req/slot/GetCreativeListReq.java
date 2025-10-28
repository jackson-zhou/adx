package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Created by Szl on 2021/11/2 11:44
 * @author Szl
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetCreativeListReq extends PageReq {
    @ApiModelProperty("提供 创意编号查询")
    private Integer creativeId;

    @ApiModelProperty("提供 计划名称或者计划编号 模糊查询")
    private String  searchKey;

    @ApiModelProperty("提供 计划状态 0-暂停 1-启动 2-删除 3-所有未删除计划")
    private Integer planState;

    @ApiModelProperty("提供 创意计划 0-暂停 1-启动 2-删除 3-所有未删除计划")
    private Integer creativeSet;

    @ApiModelProperty("提供 创意类型（广告位类型：1-开屏，2-信息流，3-插屏，4-Banner，5-激励视频） ")
    private Integer creativeType;

    @ApiModelProperty("提供 模板尺寸编号")
    private Integer templateId;

    @ApiModelProperty("时间段查询 提供 开始查询时间 开始：202110 ")
    private Integer startTime;

    @ApiModelProperty("时间段查询 提供 结束查询时间 结束：202201")
    private Integer endTime;
}
