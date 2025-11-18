package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by cjf on 2023/03/17.
 */
@Data
public class GetClkCoordCSVRes {
    @ApiModelProperty("渠道名称")
    private String channelName;
     @ApiModelProperty("渠道广告位ID")
    private String slotId;
     @ApiModelProperty("渠道广告位名称")
    private String slotName;
     @ApiModelProperty("DSP名称")
    private String dspName;
     @ApiModelProperty("DSP广告位ID")
    private String dspSlotCode;
     @ApiModelProperty("DSP广告位名称")
    private String dspSlotName;
    @ApiModelProperty("dx")
    private Integer dx;
    @ApiModelProperty("dy")
    private Integer dy;
    @ApiModelProperty("ux")
    private Integer ux;
    @ApiModelProperty("uy")
    private Integer uy;
    @ApiModelProperty("sw")
    private Integer sw;
    @ApiModelProperty("sh")
    private Integer sh;
    @ApiModelProperty("sld")
    private String sld;

}



