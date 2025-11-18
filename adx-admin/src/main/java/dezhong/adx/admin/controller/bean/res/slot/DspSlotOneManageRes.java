package com.dezhong.adx.admin.controller.bean.res.slot;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * Created by Szl on 2021/10/13 17:02
 */
@Data
public class DspSlotOneManageRes {

    @ApiModelProperty("广告位编号")
    private Integer dspSlotId;

    @ApiModelProperty("广告位名称")
    private String dspSlotName;

    @ApiModelProperty("广告位code")
    private String dspSlotCode;

    @ApiModelProperty("广告类型名称")
    private String slotTypeName;
    @ApiModelProperty("广告位类型编号")
    private Integer slotTypeId;

    @ApiModelProperty("应用名称")
    private String appName;
    @ApiModelProperty("包名")
    private String appBundle;

    @ApiModelProperty("DSP名称")
    private String dspName;

    @ApiModelProperty("预算类型 0-CPM ,1-CPD ,2-CPA")
    private Integer billingType;

    @ApiModelProperty("合作模式  0-固价 1-分成 2-竞价")
    private Integer settlementType;

    @ApiModelProperty("QPS")
    private Integer maxQps;




    /** 将此字段隐藏 */
    @JSONField(serialize = false)
    private String budget;

    @ApiModelProperty("上游预算")
    private List<GetDspBudget> budgetNameIdList;

    @ApiModelProperty("流量配置集合")
    private List<DspSlotOneFlowSetRes> dspSlotOneFlowSetList;


    @ApiModelProperty("广告位设备类型  1- Android  2 - ios    3 - 鸿蒙 4 - 其他")
    private Integer appType;
}
