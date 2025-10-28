package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2022/3/24 17:41
 */
@Data
public class UpdateModifyOddReq {
    @ApiModelProperty("必须 提供唯一id")
    private Integer reportId;

    @ApiModelProperty("必须 提供快递单号")
    private String odd;
}
