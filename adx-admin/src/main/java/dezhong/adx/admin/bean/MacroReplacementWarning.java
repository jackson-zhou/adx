package com.dezhong.adx.admin.bean;

import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2024/01/09.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MacroReplacementWarning {

    @ApiModelProperty("渠道广告名称")
    private String slotName;

    @ApiModelProperty("DSP广告位名称")
    private String dspSlotName;

    @ApiModelProperty("渠道名称")
    private String channelName;
    @ColumnWidth(10)
    @ApiModelProperty("DSP名称")
    private String dspName;

    @ApiModelProperty("渠道广告位编号")
    private Integer slotId;

    @ApiModelProperty("DSP广告位编号")
    private Integer dspSlotId;

    @ApiModelProperty("广告实际宽度")
    private Double sw;

    @ApiModelProperty("广告实际高度")
    private Double sh;

    @ApiModelProperty("用户按下横坐标替换数")
    private Double downX;

    @ApiModelProperty("用户按下纵坐标替换数")
    private Double downY;

    @ApiModelProperty("用户抬起横坐标替换数")
    private Double upX;

    @ApiModelProperty("用户抬起纵坐标替换数")
    private Double upY;


    @ApiModelProperty("时间戳替换数")
    private Double ts;

    @ApiModelProperty("毫秒级时间戳替换数")
    private Double tss;
}
