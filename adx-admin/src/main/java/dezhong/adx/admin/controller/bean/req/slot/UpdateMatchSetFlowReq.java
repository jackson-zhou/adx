package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.res.slot.MatchSetFlowListRes;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2021/12/7 20:36
 */
@Data
public class UpdateMatchSetFlowReq {

    @ApiModelProperty("提供slotId")
    private Integer slotId;


    @ApiModelProperty("DSP广告位编号")
    private Integer dspSlotId;

    @ApiModelProperty("配置信息")
    private MatchSetFlowListRes matchSetFlowListRes;
}
