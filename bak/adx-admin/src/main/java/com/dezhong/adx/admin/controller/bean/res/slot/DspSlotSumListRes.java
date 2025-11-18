package com.dezhong.adx.admin.controller.bean.res.slot;

import com.dezhong.adx.admin.controller.bean.res.report.BaseReportRes;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author Created by Szl on
 * @date 2021/11/19 14:46
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DspSlotSumListRes extends BaseReportRes {
    @ApiModelProperty("广告名称")
    private String slotName;
    @ApiModelProperty("广告位名称")
    private String dspSlotName;
    @ApiModelProperty("广告位Code")
    private String dspSlotCode;
}
