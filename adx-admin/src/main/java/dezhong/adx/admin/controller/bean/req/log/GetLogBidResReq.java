package com.dezhong.adx.admin.controller.bean.req.log;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import jakarta.validation.constraints.NotBlank;

/**
 * @author Szl
 * @date 2022/3/30 10:39
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetLogBidResReq extends PageReq {
    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("广告位编号")
    private Integer slotId;

    @ApiModelProperty("DSP编号")
    private Integer dspId;

    @ApiModelProperty("DSP广告编号")
    private Integer dspSlotId;

    @ApiModelProperty("按小时或天 2-按小时，1-按天")
    private Integer hoursOrDays;

    @NotBlank(message = "开始时间不能为空")
    @ApiModelProperty(value = "开始时间", required = true, dataType = "String")
    private Integer startTime;

    @NotBlank(message = "结束时间不能为空")
    @ApiModelProperty(value = "结束时间", required = true, dataType = "String")
    private Integer endTime;

    @ApiModelProperty(hidden = true)
    private Integer start;

    public Integer getStart() {
        return (getPageNum() - 1) * getPageSize();
    }

}
