package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by cjf on 2021/04/19.
 */
@Data
public class SlotNameRes {

    @ApiModelProperty("广告位编号")
    private Integer slotId;
    @ApiModelProperty("广告位名称")
    private String slotName;
    @ApiModelProperty("app类型")
    private Integer appType;
}
