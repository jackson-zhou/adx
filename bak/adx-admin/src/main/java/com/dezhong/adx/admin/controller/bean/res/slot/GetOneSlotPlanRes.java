package com.dezhong.adx.admin.controller.bean.res.slot;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * Created by Szl on 2021/10/31 9:47
 */
@Data
public class GetOneSlotPlanRes {
    @ApiModelProperty("广告计划编号")
    private Integer planId;
    @ApiModelProperty("用户dsp编号（投放预算）")
    private Integer dspId;
    @ApiModelProperty("广告dsp编号（对应预算方广告位）")
    private Integer dspSlotId;
    @ApiModelProperty("计划名称")
    private String planName;
    @ApiModelProperty("控制方式（0-控制展示量 1-控制点击量 2-控制唤醒量）")
    private Integer controlWay;
    @ApiModelProperty("日量级")
    private Integer dailyWeight;
    @ApiModelProperty("开始投放时间 ")
    private String startTime;
    @ApiModelProperty("结束投放时间")
    private String endTime;
    @ApiModelProperty("投放时间(\n" +
            "     比如定向到周日的16点，17点，29点投放，在周二的8点，9点，10点投放，在MySQL里记录为 “0|(16|17|20)|2(08|09|10)”）,全部用0替代) ")
    private String putTime;
    @ApiModelProperty("是否均匀投放（0-否 1-是）")
    private Integer isEvenly;

    /** 将此字段隐藏 */
    @JSONField(serialize = false)
    private String modelIds;


    @ApiModelProperty("投放方式（0-通透 1-定向投放）")
    private Integer putWay;
    @ApiModelProperty("人群包路径")
    private String testUrl;

    @ApiModelProperty("已选中的 投放机型 编号与名称")
    private List<ModelRes> modelResList;

    @ApiModelProperty("以匹配媒体集合")
    private List<SlotPlanMediaRes> slotPlanMediaRes;
}
