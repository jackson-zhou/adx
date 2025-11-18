package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/9/24 15:57
 */
@Data
public class GetSlotTypeNameRes {

    @ApiModelProperty("类型编号")
    private Integer slotTypeId;
    @ApiModelProperty("类型名称")
    private String slotTypeName;
}
