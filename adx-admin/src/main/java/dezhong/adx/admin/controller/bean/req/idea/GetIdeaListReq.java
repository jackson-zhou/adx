package com.dezhong.adx.admin.controller.bean.req.idea;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigInteger;
/**
 * Created by zby
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetIdeaListReq extends PageReq {

    @ApiModelProperty("提供 创意ID")
    private Integer ideaId;

    @ApiModelProperty("提供 DSP ID")
    private Integer dspId;

    @ApiModelProperty("提供 DSP 广告位ID")
    private Integer dspSlotId;


    @ApiModelProperty("时间段查询 提供 开始查询时间 开始：2021102423 ")
    private BigInteger startTime;

    @ApiModelProperty("时间段查询 提供 结束查询时间 结束：2022011521 ")
    private BigInteger endTime;

    @ApiModelProperty("提供 任务ID")
    private Integer taskId;

    @ApiModelProperty("创意类型：1-banner，2-开屏，3-插屏，4-原生，5-激励视频")
    private Integer ideaType;

    @ApiModelProperty("提供 状态 1-开启 ，2-禁用 ，3-删除")
    private Integer ideaStatus;
}
