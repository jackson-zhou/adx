package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @author zby 2022-09-13 17:08:54
 */
@Data
public class DauInspectionRes {

    @ApiModelProperty("日期")
    private String date;

    @ApiModelProperty("广告位dau数据集合")
    private List<SlotDauNum> slotDauNumList;

    @ApiModelProperty("合并后DAU总数")
    private Long sumDauNum;

}
