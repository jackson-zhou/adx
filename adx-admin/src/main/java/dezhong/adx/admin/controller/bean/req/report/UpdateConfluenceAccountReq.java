package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/27 18:14
 */
@Data
public class UpdateConfluenceAccountReq {
    @ApiModelProperty("提供要修改的编号 ")
    private Integer reportId;

    @ApiModelProperty("提供状态 0-已结算 1-未结算")
    private Integer state;

}
