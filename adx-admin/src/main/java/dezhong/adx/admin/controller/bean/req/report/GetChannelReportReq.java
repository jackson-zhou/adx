package com.dezhong.adx.admin.controller.bean.req.report;

import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import jakarta.validation.constraints.NotBlank;
import java.util.List;


/**
 * @author by cjf on 2021/04/19.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class GetChannelReportReq extends PageReq {

    @NotBlank(message = "开始时间不能为空")
    @ApiModelProperty(value = "开始时间",required = true, dataType = "String")
    private String startTime;

    @NotBlank(message = "结束时间不能为空")
    @ApiModelProperty(value = "结束时间",required = true, dataType = "String")
    private String endTime;

    @ApiModelProperty(value = "渠道ID")
    private String  channelId;

    @ApiModelProperty(value = "DSP编号")
    private Integer  dspId;

    @ApiModelProperty(value = "DSP广告位编号 多选（多个或单个）以逗号分开“,“")
    private String dspSlotIdList;

//    @JSONField(serialize = false)
//    private List<Integer> dspSlotIds;

    @ApiModelProperty(value = "广告位编号 多选（多个或单个）以逗号分开“,“")
    private String slotIdList;

    @ApiModelProperty(value = "渠道广告id")
    private Integer slotId;

    @ApiModelProperty(value = "是否按日展示(1,是 2，否)")
    private Integer isDay;

    @ApiModelProperty(value = "是否按小时展示(1,是 2，否)")
    private Integer isHour;

    @ApiModelProperty(value = "是否按照月份展示(1, 是 2，否)")
    private Integer isMonth;

    @ApiModelProperty(value = "按小时或天展示(0,正常,1,天 2,小时 3 月份)")
    private Integer isDayHourMonth;

    @ApiModelProperty(value = "广告位类型")
    private Integer slotTypeId;

    @ApiModelProperty(value = "所属上游预算")
    private String budget;

    @ApiModelProperty(value = "DSP广告code")
    private String dspSlotCode;
    private String timeHour;
    /**
     * 是否按照 dsp_id,slot_id 分组。
     */
    private Integer tag;

    @ApiModelProperty("备注信息")
    private String remark;
    @ApiModelProperty("DSP广告位设备类型 1- Android  2 - ios  3 - 鸿蒙  4-其他")
    private Integer appType;

}
