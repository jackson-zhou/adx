package com.dezhong.adx.admin.controller.bean.res.slot;

import com.dezhong.adx.admin.controller.bean.res.report.BaseChannelReportRes;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2021/08/06.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetChannelSlotReportRes extends BaseChannelReportRes {

    @ApiModelProperty("广告位编号")
    private Integer slotId;
    @ApiModelProperty("广告位名称")
    private String slotName;
}
