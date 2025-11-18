package com.dezhong.adx.admin.controller.bean.req.report;

import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

/**
 * @author by cjf on 2021/09/01.
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetDspReportReq extends PageReq {

    @NotBlank(message = "开始时间不能为空")
    @ApiModelProperty(value = "开始时间", required = true, dataType = "String")
    private String startTime;

    @NotBlank(message = "结束时间不能为空")
    @ApiModelProperty(value = "结束时间", required = true, dataType = "String")
    private String endTime;

    @ApiModelProperty(value = "DSP编号")
    private Integer dspId;

    @ApiModelProperty(value = "DSP广告位编号 多选（多个或单个）以逗号分开“,“")
    private String dspSlotIdList;

//    @JSONField(serialize = false)
//    private List<Integer> dspSlotIds;

    @ApiModelProperty(value = "是否按日展示(1,是 2，否)")
    private Integer isDay;

    @ApiModelProperty(value = "是否按小时展示(1,是 2，否)")
    private Integer isHour;

    @ApiModelProperty(value = "是否按月份展示(1,是 2，否)")
    private Integer isMonth;

    @ApiModelProperty(value = "DSP上游预算")
    private String budget;

    @ApiModelProperty(value = "广告类型")
    private Integer slotTypeId;

    @ApiModelProperty("备注信息")
    private String remark;

    @ApiModelProperty("标签")
    private String tag;

    @ApiModelProperty("DSP广告位设备类型 1- Android  2 - ios  3 - 鸿蒙  4-其他")
    private Integer appType;

    @ApiModelProperty("主体唯一编号")
    private Integer subjectId;

}
