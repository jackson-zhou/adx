package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;
import org.apache.poi.ss.formula.functions.T;

/**
 * @author zby  2022/12/7 11:52
 */
@Data
@Accessors(chain=true)
public class SlotDauNum {
    @ApiModelProperty("广告位名称")
    private String slotName;
    @ApiModelProperty("DauNum")
    private Long dauNum;
    @ApiModelProperty("slotID")
    private Integer slotId;
}
