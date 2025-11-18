package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by cjf on 2021/05/29.
 */
@Data
public class GetChannelSlotNameDimReq {
    @ApiModelProperty("渠道广告位名称")
    private String slotName;
}
