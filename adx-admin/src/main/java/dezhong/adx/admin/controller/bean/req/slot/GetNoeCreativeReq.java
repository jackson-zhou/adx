package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Created by Szl on
 * @date 2021/11/3 16:13
 */
@Data
public class GetNoeCreativeReq {
    @ApiModelProperty("提供 创意广告编号")
    private Integer creativeId;
}
