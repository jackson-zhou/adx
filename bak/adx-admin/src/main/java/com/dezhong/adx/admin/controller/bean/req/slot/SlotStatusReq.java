package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zby
 * @date 2022年5月27日
 */
@Data
public class SlotStatusReq {
    @ApiModelProperty("广告位ID")
    private Integer  slotId;
    @ApiModelProperty("1 删除 0 未删除")
    private Integer slotStatus;
}
