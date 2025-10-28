package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Created by Szl on
 * @date 2021/11/9 11:05
 */
@Data
public class ReviseVerifyInfoReq {
    @ApiModelProperty("提供 审核编号")
    private Integer verifyId;

    @ApiModelProperty("提供 关联的广告创意ID")
    private Integer creativeId;

    @ApiModelProperty("提供 审核状态 - 0-未审核 1-已通过 2-未通过")
    private Integer channelVerifyStatus;
}
