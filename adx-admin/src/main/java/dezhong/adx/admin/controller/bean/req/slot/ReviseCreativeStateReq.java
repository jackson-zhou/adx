package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Created by Szl on
 * @date 2021/11/5 10:42
 */
@Data
public class ReviseCreativeStateReq {
    @ApiModelProperty("提供 被修改的创意编号")
    private Integer creativeId;

    @ApiModelProperty("提供 创意状态 0暂停 1-启动 2-删除")
    private Integer creativeSet;
}
