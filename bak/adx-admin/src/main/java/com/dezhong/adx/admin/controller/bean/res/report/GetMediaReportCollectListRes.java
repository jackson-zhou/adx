package com.dezhong.adx.admin.controller.bean.res.report;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Szl
 * @date 2022/3/21 11:24
 */
@Data
public class GetMediaReportCollectListRes {
    @ApiModelProperty("唯一编号")
    private Integer reportId;
    @ApiModelProperty("创建日期")
    private Integer dateCreated;
    @ApiModelProperty("日期时间")
    private Integer reportDate;
    @ApiModelProperty("已结金额")
    private BigDecimal alreadyExpenses;
    @ApiModelProperty("待结金额")
    private BigDecimal awaitExpenses;

    @JSONField(serialize = false)
    private String ticketUrl;

    @ApiModelProperty("结算方式 ")
    private String settleWay;
    @ApiModelProperty("票据的路径")
    private List<String> ticketUrls;
    @ApiModelProperty("快递单号")
    private String odd;
    @ApiModelProperty("是否结算（0-已付款，1-不通过，2-待审核/审核中，3-待提现/申请提现）")
    private Integer isAccount;
    @ApiModelProperty("备注")
    private String remark;
}
