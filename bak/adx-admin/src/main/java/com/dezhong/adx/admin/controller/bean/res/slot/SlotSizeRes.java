package com.dezhong.adx.admin.controller.bean.res.slot;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/9/29 10:19
 */
@Data
public class SlotSizeRes{
    @ApiModelProperty("广告大小编号")
    private Integer sizeId;

    @ApiModelProperty("广告大小")
    private String slotSize;
}
