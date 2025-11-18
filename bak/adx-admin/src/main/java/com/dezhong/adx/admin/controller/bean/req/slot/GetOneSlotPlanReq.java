package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/31 11:40
 */
@Data
public class GetOneSlotPlanReq {
    @ApiModelProperty("请提供 唯一编号")
    private Integer planId;
}
