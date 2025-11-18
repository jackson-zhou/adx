package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/28 15:43
 * @author Hasee
 */
@Data
public class BillStateReq {
    @ApiModelProperty("票据状态 （0-已开票 1-未开票）")
    private Integer isTicket;

    @ApiModelProperty("提供 修改的编号")
    private Integer reportId;
}
