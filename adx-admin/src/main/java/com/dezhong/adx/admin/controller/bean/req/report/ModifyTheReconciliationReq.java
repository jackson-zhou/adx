package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2022/3/18 11:35
 */
@Data
public class ModifyTheReconciliationReq {
    @ApiModelProperty("必须 提供唯一id")
    private Integer reportId;

    @ApiModelProperty("是否结算（0-已付款，1-不通过，2-待审核/审核中，3-待提现/申请提现）")
    private Integer isAccount;

    @ApiModelProperty("备注")
    private String remark;
}
