package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/08/03.
 */
@Data
public class AddSlotFlowReq {

    @ApiModelProperty("广告位编号")
    private Integer slotId;
    private List<SlotFlowReq> slotFlow;

}
