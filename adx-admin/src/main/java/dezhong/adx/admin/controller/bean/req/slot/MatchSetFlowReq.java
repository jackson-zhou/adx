package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.res.slot.MatchSetFlowListRes;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import java.util.List;

/**
 * Created by Szl on 2021/10/12 18:59
 */
@Data
public class MatchSetFlowReq {
    @ApiModelProperty("提供slotId")
    @NotNull(message = "slotId 不允许为空")
    private Integer slotId;

    @ApiModelProperty("DSP广告位编号集合")
    private List<Integer> dspSlotIds;


    @ApiModelProperty("配置信息")
    private MatchSetFlowListRes matchSetFlowListRes;
}
