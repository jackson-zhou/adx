package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Created by Szl on
 * @date 2021/11/5 10:20
 */
@Data
public class UpdatePlanStateReq {
    @ApiModelProperty("提供 被修改状态的广告计划编号")
    private Integer planId;

    @ApiModelProperty("提供 状态（0-暂停 1-开启 2-删除）")
    private Integer state;
}
