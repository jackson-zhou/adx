package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * Created by Szl on 2021/10/12 14:45
 */
@Data
public class GetOneDspInfoRes {
    @ApiModelProperty("主键编号")
    private Integer dspSlotId;
    @ApiModelProperty("广告位名称")
    private String dspSlotName;
    @ApiModelProperty("广告位ID")
    private String dspSlotCode;
    @ApiModelProperty("所属DSP")
    private String dspName;
    @ApiModelProperty("预算类型")
    private Integer billingType;
    @ApiModelProperty("扩展字段")
    private String dspSlotExt;
    @ApiModelProperty("创建时间")
    private String createTime;
    @ApiModelProperty("状态0.开启，1.禁用")
    private Integer isEnable;
    @ApiModelProperty("qps")
    private Integer maxQps;
    @ApiModelProperty("合作模式")
    private Integer settlementType;
    @ApiModelProperty("cpm价格")
    private Double cpmPrice;
    @ApiModelProperty("上游预算")
    private String budget;
    @ApiModelProperty("所属dsp")
    private Integer dspId;
    @ApiModelProperty("广告类型Id")
    private Integer slotTypeId;
    @ApiModelProperty("广告类型")
    private String slotTypeName;
    @ApiModelProperty("DSP 应用名称")
    private String appName;
    @ApiModelProperty("DSP 应用包名")
    private String appBundle;
    @ApiModelProperty("DSP 应用版本")
    private String appVer;
    @ApiModelProperty("路由地址")
    private String routeAddress;

    @ApiModelProperty("已匹配媒体集合")
    private List<GetSlotFlowList> slotFlowList;

    @ApiModelProperty("设备类型 1 Android 2 IOS 3 鸿蒙 4 其他")
    private Integer appType;

    @ApiModelProperty("限制流量的类型 1 展示 2 请求  0 空")
    private Integer dspFlowType;
    @ApiModelProperty("流量值")
    private Integer dspFlowSize;

    @ApiModelProperty("标签")
    private String tag;
    @ApiModelProperty("主体id（用于区分属于那个广告主的预算id）")
    private Integer subjectId;


}
