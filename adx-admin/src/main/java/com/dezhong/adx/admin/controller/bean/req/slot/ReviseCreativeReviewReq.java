package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Created by Szl on
 * @date 2021/11/9 11:37
 */
@Data
public class ReviseCreativeReviewReq {
    @ApiModelProperty("提供 创意编号")
    private Integer creativeId;

    @ApiModelProperty("提供 管理员的审核状态 0-未审核 1-已通过 2-未通过")
    private Integer creativeStatus;
}
