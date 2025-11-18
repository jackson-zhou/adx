package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Created by Szl on 2021/10/11 18:43
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddDspSlotInfoReq {
    @ApiModelProperty("广告位ID")
    private String dspSlotCode;
    @ApiModelProperty("选择DSP")
    private Integer dspId;
    @ApiModelProperty("广告类型编号")
    private Integer slotTypeId;
    @ApiModelProperty("广告位名称")
    private String dspSlotName;
    @ApiModelProperty("上游预算")
    private String budget;
    @ApiModelProperty("预算类型")
    private Integer billingType;
    @ApiModelProperty("合作模式")
    private Integer settlementType;
    @ApiModelProperty("填写COM价格，预算类型需选固价才可添加")
    private Double cpmPrice;
    @ApiModelProperty("扩展字段")
    private String dspSlotExt;
    @ApiModelProperty("QPS")
    private Integer maxQps;
    @ApiModelProperty("DSP 应用名称")
    private String appName;
    @ApiModelProperty("DSP 应用包名")
    private String appBundle;
    @ApiModelProperty("DSP 应用版本")
    private String appVer;
    @ApiModelProperty("路由地址")
    private String routeAddress;
    @ApiModelProperty("设备类型 1 Android 2 IOS 3 鸿蒙 4 其他")
    private Integer appType;
    @ApiModelProperty("备注信息")
    private String remark;

    @ApiModelProperty("限制流量的类型 1 展示 2 请求")
    private Integer flowType;
    @ApiModelProperty("流量值")
    private Integer flowSize;

    @ApiModelProperty("标签")
    private String tag;
    @ApiModelProperty("主体id（用于区分属于那个广告主的预算id）")
    private Integer subjectId;

}
