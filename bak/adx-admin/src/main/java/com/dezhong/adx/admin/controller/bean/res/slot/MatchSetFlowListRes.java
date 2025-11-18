package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/13 21:32
 * @author 32887
 */
@Data
public class MatchSetFlowListRes {
    @ApiModelProperty("广告流量编号 如果等于0 则触发当前广告位id下一键修改功能！")
    private Integer flowId;


    @ApiModelProperty("流量值配置")
    private Integer flowSize;

    @ApiModelProperty("流量类型，1-展示限制，2-请求限制，3-点击限制")
    private Integer flowType;

    @ApiModelProperty("是否开启均匀投放")
    private Integer isEvenly;

    @ApiModelProperty("开始投放时间")
    private String startTime;

    @ApiModelProperty("结束投放时间")
    private String endTime;

    @ApiModelProperty("投放时段")
    private String putTime;

    @ApiModelProperty("优先级")
    private Integer slotOrder;

    @ApiModelProperty("渠道价格 单位：分")
    private Integer channelBidfloor;

    @ApiModelProperty("预算价格 单位：分")
    private Integer dspBidfloor;

    @ApiModelProperty("预留利润")
    private Integer profitRate;

    @ApiModelProperty("分成比例")
    private String dividedInto;

    @ApiModelProperty("扣量比例")
    private String deduction;

    @ApiModelProperty("请求量限制")
    private Integer requestLimits;

    @ApiModelProperty("置顶排序")
    private Integer sort;

    @ApiModelProperty("手机型号 如 1,2,3,4,5,6,")
    private String phoneBrand;

    @ApiModelProperty("是否自动提价：0-否 1-是")
    private Integer autoPrice;

    @ApiModelProperty("是否开启秒针过滤：0-否 1-是")
    private Integer rtaStatus;

    @ApiModelProperty("是否取消频控，0-否，1-是")
    private Integer frequencyControlStatus;

    @ApiModelProperty("qps 限制")
    private Integer qps;


    @ApiModelProperty("指定地区")
    private String specificArea;
    @ApiModelProperty("指定地区编号")
    private String areaId;

    @ApiModelProperty("过滤关键字")
    private String keyword;

    @ApiModelProperty("秒针限量数值")
    private Integer secondHandSize;
}
