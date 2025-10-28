package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by cjf on 2023/04/19.
 */
@Data
public class ClkBehaviorListRes {

    @ApiModelProperty(value = "日期")
    private String timeHour;
    @ApiModelProperty(value = "渠道名称")
    private String channelName;
    @ApiModelProperty(value = "DSP名称")
    private String dspName;
    @ApiModelProperty(value = "渠道广告位名称")
    private String slotName;
    @ApiModelProperty(value = "DSP广告位名称")
    private String dspSlotName;
    @ApiModelProperty(value = "广告位编号")
    private Integer slotId;
    @ApiModelProperty(value = "常规触屏点击")
    private Integer regular;
    @ApiModelProperty(value = "滑动点击")
    private Integer swipe;
    @ApiModelProperty(value = "摇一摇")
    private Integer shake;
    @ApiModelProperty(value = "自定义手势")
    private Integer customGestures;
    @ApiModelProperty(value = "扭一扭")
    private Integer twist;
    @ApiModelProperty(value = "擦除")
    private Integer erase;
    @ApiModelProperty(value = "异常行为")
    private Integer abnormal;
    @ApiModelProperty(value = "替换比例")
    private Integer replaceRatio;

}
