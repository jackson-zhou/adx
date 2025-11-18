package com.dezhong.adx.admin.controller.bean.req.link;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by cjf on 2024/04/22.
 */
@Data
public class UpdateDspLinkReq {

    @ApiModelProperty("链接编号")
    private Integer linkId;
    @ApiModelProperty("dsp编号")
    private Integer dspId;
    @ApiModelProperty("平台：1-Android，2-IOS，3-Android+IOS，4-快应用")
    private Integer linkPlatform;
    @ApiModelProperty("链接名称")
    private String linkName;
    @ApiModelProperty("链接渠道号")
    private String linkChannel;
    @ApiModelProperty("投放链接")
    private String linkUrl;
    @ApiModelProperty("唤起链接")
    private String deeplink;
    @ApiModelProperty("上报链接")
    private String reportUrl;
    @ApiModelProperty("备注")
    private String linkRemark;
    @ApiModelProperty("扩展信息")
    private String linkExt;
}
