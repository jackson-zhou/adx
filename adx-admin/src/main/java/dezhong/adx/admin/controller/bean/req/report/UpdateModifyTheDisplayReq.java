package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2022/3/18 11:24
 */
@Data
public class UpdateModifyTheDisplayReq {
    @ApiModelProperty("必须 提供唯一id")
    private Integer reportId;

    @ApiModelProperty("必须 提供展示状态 0-已展示，1-未展示")
    private Integer isShow;
}
