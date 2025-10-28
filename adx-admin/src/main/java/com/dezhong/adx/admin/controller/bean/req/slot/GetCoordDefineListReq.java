package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author zby  2022/6/1 19:18
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetCoordDefineListReq extends PageReq {

    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("DSP编号")
    private Integer dspId;

    @ApiModelProperty("渠道广告位编号")
    private Integer slotId;

    @ApiModelProperty("DSP广告位编号")
    private Integer dspSlotId;

    @ApiModelProperty("应用类型：1 为 Android，2 为 ios, 3 为 鸿蒙 ， 4 为 其他")
    private Integer appType;

    @ApiModelProperty(value = "开始时间", required = true)
    private Integer startTime;

    @ApiModelProperty(value = "结束时间", required = true)
    private Integer endTime;

    @ApiModelProperty("1.正常  2.时  3.日  4.月 ")
    private Integer showType;
}
