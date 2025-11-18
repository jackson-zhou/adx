package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zby  2022/6/2 11:11
 */
@Data
public class AddCoordDefineListReq {

    @ApiModelProperty("数据上报的时间")
    private Integer timeHour;

    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("DSP编号")
    private Integer dspId;

    @ApiModelProperty("渠道广告位编号")
    private Integer slotId;

    @ApiModelProperty("DSP广告位编号")
    private Integer dspSlotId;

    @ApiModelProperty("用户按下横坐标替换次数")
    private Integer downX;

    @ApiModelProperty("用户按下纵坐标替换次数")
    private Integer downY;

    @ApiModelProperty("用户抬起横坐标替换次数")
    private Integer upX;

    @ApiModelProperty("用户抬起纵坐标替换次数")
    private Integer upY;

    @ApiModelProperty("状态标记 0 表示未合并  1 已合并")
    private Integer mark;

    @ApiModelProperty("有效点击量")
    private Integer uniClkSmt;
}
