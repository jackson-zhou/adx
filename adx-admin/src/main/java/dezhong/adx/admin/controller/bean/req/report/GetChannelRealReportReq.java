package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import jakarta.validation.constraints.NotBlank;


/**
 * @author by cjf on 2021/04/19.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class GetChannelRealReportReq extends PageReq {

    @NotBlank(message = "开始时间不能为空")
    @ApiModelProperty(value = "开始时间  默认当天 精确到天",required = true, dataType = "String")
    private String startTime;

    @NotBlank(message = "结束时间不能为空")
    @ApiModelProperty(value = "结束时间  默认当天 精确到天",required = true, dataType = "String")
    private String endTime;

    @ApiModelProperty(value = "渠道ID")
    private Integer  channelId;

    @ApiModelProperty(value = "广告位编号 多选（多个或单个）以逗号分开“,“")
    private String slotIdList;

    @ApiModelProperty(value = "显示方式维度   0 默认 1 按日 2 按时 3 按月")
    private Integer showType;
}
