package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/28 17:37
 */
@Data
public class GetBrandModelListRes {
    @ApiModelProperty("设备编号")
    private Integer Id;

    @ApiModelProperty("设备名称")
    private String name;

}
