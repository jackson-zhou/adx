package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/20 16:51
 */
@Data
public class DeleteFlowsReq {
    @ApiModelProperty("删除单个多个已匹配媒体如：1，2，3，4，5  单个 1   或 1，")
    private String slotId;

    @ApiModelProperty("删除单个多个已匹配媒体如：1，2，3，4，5  单个 1   或 1，")
    private String dspSlotId;
}
