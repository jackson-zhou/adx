package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2021/08/03.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetSlotFlowListReq extends PageReq {
    @ApiModelProperty("渠道编号")
    private Integer channelId;
    @ApiModelProperty("广告位类型： 1\t横幅（banner）2\t开屏（splashscreen）3\t插屏（interstitial）4\t原生（native）5\t视频（video")
    private Integer slotType;
    @ApiModelProperty("搜索关键字")
    private String searchKey;
}
