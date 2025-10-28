package com.dezhong.adx.admin.controller.bean.res.subject;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by szl on 2023/6/6 12:02.
 */
@Data
public class GetSubjectListRes {
    @ApiModelProperty("主题唯一编号")
    private Integer subjectId;
    @ApiModelProperty("主题名称")
    private String subjectName;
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
    @ApiModelProperty("主题类型（1：以我们结算主体，2：广告主主体区分）")
    private Integer subjectType;
    @ApiModelProperty("公司签约主体信息ID")
    private Integer contractingPartyId;
    @ApiModelProperty("公司签约主体信息")
    private String contractingPartyName;
}
