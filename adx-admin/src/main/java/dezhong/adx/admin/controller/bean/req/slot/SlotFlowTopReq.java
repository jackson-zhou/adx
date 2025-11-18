package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;


/**
 * Created by Szl on 2021/10/14 13:22
 */
@Data
public class SlotFlowTopReq{
    @ApiModelProperty("必须 提供置顶的flow")
    private Integer flowId;
    @ApiModelProperty("必须 提供置顶类型 0-正常 1-置顶")
    private Integer sort;
}
