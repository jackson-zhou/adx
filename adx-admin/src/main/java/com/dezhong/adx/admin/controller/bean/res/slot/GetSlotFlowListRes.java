package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/08/03.
 */
@Data
public class GetSlotFlowListRes {

    @ApiModelProperty("广告位id")
    private Integer slotId;
    @ApiModelProperty("广告位名称")
    private String slotName;
    @ApiModelProperty("渠道编号")
    private Integer channelId;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("广告位类型编号")
    private Integer slotTypeId;
    @ApiModelProperty("广告位类型名称")
    private String slotTypeName;
    private List<SlotConfigInfoRes> slotConfigInfo;

}
