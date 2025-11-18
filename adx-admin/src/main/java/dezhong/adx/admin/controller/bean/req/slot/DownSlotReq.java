package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author zby 2022年7月13日
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DownSlotReq extends PageReq {
    @ApiModelProperty("渠道名称  Id")
    private Integer channelId;

    @ApiModelProperty("审核状态 0-正常  1-不通过  2-未审核")
    private Integer isEnable;

    @ApiModelProperty("广告位类型：1-开屏，2-信息流，3-插屏，4-Banner，5-激励视频")
    private Integer slotTypeId;

    @ApiModelProperty("系统尺寸搜索")
    private Integer sizeId;

    @ApiModelProperty("模糊查询 自定义广告大小")
    private String customizeSize;

    @ApiModelProperty("所有配置")
    private Integer dspSlotId;

    @ApiModelProperty("根据广告名称/编号或应用名称模糊搜索")
    private String searchKey;

    @ApiModelProperty("根据结算方式 0-固价 ，1-分成，2-RTB竞价")
    private Integer settlementType;
}
