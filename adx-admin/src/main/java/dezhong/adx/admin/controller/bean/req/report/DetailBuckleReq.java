package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/21 19:42
 */
@Data
public class DetailBuckleReq {
    @ApiModelProperty("提供 reportId")
    private Integer reportId;

    @ApiModelProperty("必须 提供 reportDate")
    private Integer reportDate;

    @ApiModelProperty("必须 提供 channelId")
    private Integer channelId;

    @ApiModelProperty("提供 展示数的扣量 拒绝小数点")
    private Integer showSmt;

    @ApiModelProperty("提供 点击数的扣量 拒绝小数点")
    private Integer clkSmt;

    @ApiModelProperty("提供 展示数的扣量 此字段需要支持小数点")
    private String expensesSmt;

    @ApiModelProperty("可选 提供 备注 限制字数 500或1000字节")
    private String remark;
}
