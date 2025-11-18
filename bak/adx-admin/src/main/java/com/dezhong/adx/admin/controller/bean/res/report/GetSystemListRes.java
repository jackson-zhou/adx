package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/9/30 16:05
 */
@Data
public class GetSystemListRes {
    @ApiModelProperty("操作系统对应编号：1-安卓，2-ios，3-鸿蒙，4-其他")
    private Integer dictValue;

    @ApiModelProperty("操作系统名称")
    private String dictLabel;

    @ApiModelProperty("操作系统唯一值")
    private String dictType;
}
