package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Created by Szl on
 * @date 2021/11/16 11:07
 */
@Data
public class SlotTemplateLimitReq {
    @ApiModelProperty("提供 尺寸编号")
    private Integer tpid;
}
