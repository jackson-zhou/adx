package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/13 17:02
 */
@Data
public class DspSlotOneFlowSetRes {
    @ApiModelProperty("广告流量编号")
    private Integer flowId;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("渠道广告名称")
    private String slotName;
    @ApiModelProperty("渠道广告ID")
    private String slotId;
    @ApiModelProperty("渠道ID")
    private Integer channelId;
    @ApiModelProperty("是否均匀投放 0-是，1-否")
    private Integer isEvenly;
    @ApiModelProperty("投放时间")
    private String putTime;
    @ApiModelProperty("优先级")
    private Integer slotOrder;
    @ApiModelProperty("渠道价格 单位：分")
    private Integer channelBidfloor;
    @ApiModelProperty("预算价格 单位：分")
    private Integer dspBidfloor;
    @ApiModelProperty("利润")
    private Integer profitRate;
    @ApiModelProperty("分成比例")
    private String dividedInto;
    @ApiModelProperty("扣量比例")
    private String deduction;
    @ApiModelProperty("预算流量")
    private Integer flowSize;
    @ApiModelProperty("流量类型，1-展示限制，2-请求限制，3-点击限制")
    private Integer flowType;
    @ApiModelProperty("开始投放时间")
    private String startTime;
    @ApiModelProperty("结束投放时间")
    private String endTime;
    @ApiModelProperty("请求量限制")
    private Integer requestLimits;
    @ApiModelProperty("排序 0-正常显示，1-置顶")
    private Integer sort;
    @ApiModelProperty("投放状态 0-启动 1-暂停")
    private Integer deliveryStatus;
    @ApiModelProperty("最后操作着")
    private String handlers;
    @ApiModelProperty("手机品牌")
    private String phoneBrand;
    @ApiModelProperty("是否自动提价 0-否，1-是")
    private Integer autoPrice;
    @ApiModelProperty("qps 限制")
    private Integer qps;
    @ApiModelProperty("指定地区")
    private String specificArea;
    @ApiModelProperty("指定地区编号")
    private String areaId;
    @ApiModelProperty("关键字")
    private String keyword;
    @ApiModelProperty("秒针限量数值")
    private Integer secondHandSize;
    @ApiModelProperty("是否启动rta（秒针）投放，0-否，1-是")
    private Integer rtaStatus;
    @ApiModelProperty("是否取消频控，0-否，1-是")
    private Integer frequencyControlStatus;

    @ApiModelProperty("设备类型 1 Android 2 IOS 3 鸿蒙 4 其他")
    private Integer appType;
}
