package com.dezhong.adx.admin.controller.bean.res.subject;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * @author by szl on 2023/6/7 11:01.
 */
@Data
public class GetSubjectMatDataRes{
    @ApiModelProperty("数据日期")
    private Integer timeHour;
    @ApiModelProperty("主体名称")
    private String subjectName;
    @ApiModelProperty("请求数")
    private BigInteger reqSmt;
    @ApiModelProperty("填充数")
    private BigInteger resSmt;
    @ApiModelProperty("填充率")
    private String fillingRate;
    @ApiModelProperty("去重展示数")
    private BigInteger uniShowSmt;
    @ApiModelProperty("展示率")
    private String  showRat;
    @ApiModelProperty("去重点击数")
    private BigInteger uniClkSmt;
    @ApiModelProperty("点击率")
    private String clickRate;
    @ApiModelProperty("支出ecpm")
    private BigDecimal channelEcpm;
    @ApiModelProperty("支出")
    private BigDecimal auctionPrice;
    @ApiModelProperty("收入ecpm")
    private Double ecpmAverage;
    @ApiModelProperty("收入")
    private BigDecimal winPrice;
    @ApiModelProperty("利润")
    private Double profit;
}
