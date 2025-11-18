package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.res.slot.MatchSetFlowListRes;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import java.util.List;

/**
 * Created by Szl on 2021/10/12 18:59
 * DSP广告位添加流量配置
 * @author root
 */
@Data
public class DspSlotMatchSetFlowReq {
    @ApiModelProperty("提供dspSlotId")
    @NotNull(message = "dspSlotId 不允许为空")
    private Integer dspSlotId;

    @ApiModelProperty("广告位编号集合")
    private List<Integer> slotIds;


    @ApiModelProperty("配置信息")
    private MatchSetFlowListRes matchSetFlowListRes;
}
