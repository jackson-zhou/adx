package com.dezhong.adx.admin.controller.bean.req.link;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2024/04/22.
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetDspLinkInfoReq extends PageReq {
    @ApiModelProperty("链接编号")
    private Integer linkId;
    @ApiModelProperty("dsp编号")
    private Integer dspId;
}

