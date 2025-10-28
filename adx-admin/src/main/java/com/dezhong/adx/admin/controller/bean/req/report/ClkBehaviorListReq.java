package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2023/04/19.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ClkBehaviorListReq extends PageReq {
    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("DSP编号")
    private Integer dspId;

    @ApiModelProperty("渠道广告位编号")
    private Integer slotId;

    @ApiModelProperty("DSP广告位编号")
    private Integer dspSlotId;

    @ApiModelProperty(value = "开始时间", required = true)
    private Integer startTime;

    @ApiModelProperty(value = "结束时间", required = true)
    private Integer endTime;

    @ApiModelProperty(value = "是否按日展示(1,是 2，否)")
    private Integer isDay;

    @ApiModelProperty(value = "是否按小时展示(1,是 2，否)")
    private Integer isHour;

    @ApiModelProperty(value = "是否按照月份展示(1, 是 2，否)")
    private Integer isMonth;
}
