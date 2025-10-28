package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Szl
 * @date 2022/3/18 17:29
 */
@Data
@Builder
public class ReconciliationFillingRes {
    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("日期")
    private String date;

    @ApiModelProperty("渠道公司")
    private String companyName;

//    @ApiModelProperty("对账信息列表")
//    private List<ReconciliationInfoRes> reconciliationInfoResList;

    @ApiModelProperty("年度")
    private String year;

    @ApiModelProperty("投放月份")
    private String month;

    @ApiModelProperty("投放开始日期")
    private String startTime;

    @ApiModelProperty("投放结束日期")
    private String endTime;

    @ApiModelProperty("投放类型")
    private String type;

    @ApiModelProperty("结算金额")
    private BigDecimal amount;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("合计")
    private BigDecimal sum;

    @ApiModelProperty("大写金额")
    private String amountCapital;

    @ApiModelProperty("贵司开户名")
    private String bankName;

    @ApiModelProperty("开户行")
    private String bank;

    @ApiModelProperty("银行账号")
    private String bankAccount;

    @ApiModelProperty("收件人")
    private String recipient;

    @ApiModelProperty("手机号")
    private String phoneNumber;

    @ApiModelProperty("收件地址")
    private String shippingAddress;

    @ApiModelProperty("开票项目")
    private String billingItems;

    @ApiModelProperty("公司名称")
    private String unitName;

    @ApiModelProperty("识别号")
    private String identifier;

    @ApiModelProperty("注册地址及电话")
    private String registeredAddressPhone;

    @ApiModelProperty("公司开户行")
    private String unitAccountName;

    @ApiModelProperty("公司银行账号")
    private String unitBankAccount;
}
