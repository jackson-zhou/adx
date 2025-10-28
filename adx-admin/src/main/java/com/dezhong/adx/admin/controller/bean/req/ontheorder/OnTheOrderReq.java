package com.dezhong.adx.admin.controller.bean.req.ontheorder;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 * @author Szl
 * @date 2022/2/28 9:57
 */
@Data
public class OnTheOrderReq {
    @ApiModelProperty(value = "标识如：dspOnThe(dsp下拉框)、channelOnThe(channel下拉框)、slotInfoOnThe(channelSlot下拉框)、slotDspOnThe(slotDsp下拉框)、appInfoOnThe(appInfo下拉框)、budgetTypeOnThe(budgetType下拉框)、slotSizeOnThe(slotSize下拉框)", required = true, dataType = "String")
    private String maker;

    @ApiModelProperty(value = "热度自增id", required = true, dataType = "Integer")
    private Integer onTheOrderId;
}
