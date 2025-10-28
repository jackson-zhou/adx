package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Created by Szl on 2021/10/15 15:09
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetKnotDataReq extends PageReq {
    @ApiModelProperty("条件 渠道名称 需要Id")
    private Integer channelId;

    @ApiModelProperty("条件 应用名称 需要Id")
    private Integer appId;

    @ApiModelProperty("条件 广告位名称 需要Id")
    private Integer slotId;

    @ApiModelProperty("条件 广告样式  需要广告类型")
    private Integer slotTypeId;

    @ApiModelProperty("条件 提供 DSP编号")
    private Integer dspId;

    @ApiModelProperty("条件 提供 DSP广告位编号")
    private Integer dspSlotId;

    @ApiModelProperty("条件 提供 是否展示（0-否 ， 1-是）")
    private Integer isShow;

    @ApiModelProperty("条件 提供 设置/展示 操作者")
    private String setShowName;

    @ApiModelProperty("条件 提供 设置/展示 操作时间")
    private String setShowTime;

    @ApiModelProperty("条件 提供 导入者 操作者")
    private String importerName;

    @ApiModelProperty("条件 提供 导入者 操作时间")
    private String importerTime;

    @ApiModelProperty("开始时间 格式 20211001")
    private Integer startTime;

    @ApiModelProperty("结束时间 格式 20211001")
    private Integer endTime;

    @ApiModelProperty("预算类型 id ")
    private Integer budget;


    @ApiModelProperty("DSP类型 1：cpm 2: cpd 3:通用")
    private Integer dspType;
}
