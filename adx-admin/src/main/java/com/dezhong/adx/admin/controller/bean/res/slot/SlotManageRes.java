package com.dezhong.adx.admin.controller.bean.res.slot;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * Created by Szl on 2021/10/12 21:11
 */
@Data
public class SlotManageRes {

    @ApiModelProperty("SlotId")
    private Integer slotId;

    @ApiModelProperty("广告位名称")
    private String slotName;

    @ApiModelProperty("广告位映射ID")
    private String mapSlotId;

    @ApiModelProperty("广告计费方式 0-CPM ,1-CPD ,2-CPA")
    private Integer billingType;
    @ApiModelProperty("是否支持dp上报")
    private Integer isDp;
    @ApiModelProperty("是否支持下载")
    private Integer isDownload;
    @ApiModelProperty("广告截图图片路径")
    private String imageUrl;
    @ApiModelProperty("访问量 PV")
    private String slotPv;
    @ApiModelProperty("渠道编号")
    private Integer channelId;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("渠道类型，1：cpm 2: cpd 3:通用")
    private Integer channelType;
    @ApiModelProperty("应用编号")
    private Integer appId;
    @ApiModelProperty("应用名称")
    private String appName;
    @ApiModelProperty("包名")
    private String appBundle;
    @ApiModelProperty("广告位类型")
    private Integer slotTypeId;
    @ApiModelProperty("尺寸Id 如果sizeId有值或者sizeId大于0才显示sizeId对应的尺寸")
    private Integer sizeId;
    @ApiModelProperty("广告大小，选择")
    private String slotSize;
    @ApiModelProperty("自定义尺寸大小 显示自定义条件必须满足 sizeId是0 或者 sizeId 是 空的")
    private String  customizeSize;
    @ApiModelProperty("结算方式")
    private Integer settlementType;
    @ApiModelProperty("结算价格")
    private Integer lowPrice;
    @ApiModelProperty("审核状态")
    private Integer isEnable;
    @ApiModelProperty("审核备注（描述）")
    private String reason;
    @ApiModelProperty("修改时间")
    private String updateTime;
    @ApiModelProperty("媒体集合")
    private List<SlotFlowSetRes> slotFlowSetList;

    /** 将此字段隐藏 */
    @JSONField(serialize = false)
    private String budget;

    @ApiModelProperty("包含预算集合")
    private List<GetDspBudget> budgetNameIdList;

    @ApiModelProperty("dsp剩余多久后过期")
    private String test;

    @ApiModelProperty("设备类型 1 Android 2 IOS 3 鸿蒙 4 其他 ")
    private String appType;

    public void appTypeMap(){
        if ("1".equals(getAppType())) {
            setAppType("Android");
        } else if ("2".equals(getAppType())) {
            setAppType("ios");
        } else if ("3".equals(getAppType())) {
            setAppType("鸿蒙");
        } else {
            setAppType("其他");
        }
    }

}
