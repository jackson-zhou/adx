package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author Created by Szl on
 * @date 2021/11/16 19:22
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class SlotVerfyStatusListReq extends PageReq {
    @ApiModelProperty("提供 创意编号")
    private Integer creativeId;
}
