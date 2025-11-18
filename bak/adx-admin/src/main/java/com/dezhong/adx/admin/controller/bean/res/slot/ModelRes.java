package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author Created by Szl on
 * @date 2021/11/10 15:40
 */
@Data
public class ModelRes {
    @ApiModelProperty("投放机型编号")
    private Integer id;
    @ApiModelProperty("投放机型名称")
    private String name;
}
