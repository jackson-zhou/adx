package com.dezhong.adx.admin.controller.bean.res.slot;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/08/05.
 */
@Data
public class DownSlotRes {


    @ApiModelProperty("广告位编号")
    private Integer slotId;
    @ApiModelProperty("广告名称")
    private String slotName;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("应用名称")
    private String appName;
    @ApiModelProperty("包名")
    private String appBundle;
    @ApiModelProperty("结算价格")
    private Double lowPrice;
    //0-固价,1-分成,2-RTB竞价
    @ApiModelProperty("广告结算方式")
    private String settlementType;
    // 1-横幅，2-开屏，3-插屏，4-原生，5-视频
    @ApiModelProperty("广告位类型")
    private String slotTypeId;

    @ApiModelProperty("选择已有广告尺寸编号")
    private String slotSize;
    //0-审核通过，1-未通过，2-未审核
    @ApiModelProperty("广告位状态")
    private String isEnable;

    @ApiModelProperty("修改时间")
    private String updateTime;

    @ApiModelProperty("包含预算")
    private String budget;
}
