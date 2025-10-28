package com.dezhong.adx.admin.controller.bean.res.slot;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * Created by Szl on 2021/10/13 17:02
 */
@Data
public class SlotOneManageRes {

    @ApiModelProperty("SlotId")
    private Integer SlotId;

    @ApiModelProperty("广告位名称")
    private String SlotName;

    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("应用名称")
    private String appName;
    @ApiModelProperty("包名")
    private String appBundle;
    @ApiModelProperty("广告位类型编号")
    private Integer slotTypeId;
    @ApiModelProperty("广告类型名称")
    private String slotTypeName;
    @ApiModelProperty("渠道类型，1：cpm 2: cpd 3:通用")
    private Integer channelType;
    @ApiModelProperty("广告计费方式 0-CPM ,1-CPD ,2-CPA")
    private Integer billingType;
    @ApiModelProperty("尺寸Id 如果sizeId有值或者sizeId大于0才显示sizeId对应的尺寸")
    private Integer sizeId;
    @ApiModelProperty("自定义尺寸大小 显示自定义条件必须满足 sizeId是0 或者 sizeId 是 空的")
    private String  customizeSize;
    @ApiModelProperty("结算方式")
    private Integer settlementType;
    @ApiModelProperty("结算价格")
    private Integer lowPrice;
    @ApiModelProperty("审核状态")
    private Integer isEnable;
    @ApiModelProperty("修改时间")
    private String updateTime;
    @ApiModelProperty("媒体集合")
    private List<SlotOneFlowSetRes> slotOneFlowSetList;

    /** 将此字段隐藏 */
    @JSONField(serialize = false)
    private String budget;

    @ApiModelProperty("包含预算集合")
    private List<GetDspBudget> budgetNameIdList;

    @ApiModelProperty("dsp剩余多久后过期")
    private String test;

    @ApiModelProperty("映射渠道ID")
    private String mapSlotId;

    @ApiModelProperty("广告位设备类型  1- Android  2 - ios    3 - 鸿蒙 4 - 其他")
    private Integer appType;
}
