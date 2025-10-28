package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author zby 2022-09-13 17:08:54
 */
@Data
@Accessors(chain=true)
public class DisableDauConfigReq {
    @ApiModelProperty("ID")
    private Integer dauId;

    @ApiModelProperty("状态 0 启用  1 停用")
    private Integer status;
}
