package com.dezhong.adx.admin.controller.bean.res.subject;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by szl on 2023/6/6 12:02.
 */
@Data
public class DownSubjectListRes {
    @ExcelProperty("主题名称")
    @ColumnWidth(30)
    private String subjectName;
    @ExcelProperty("收件人")
    @ColumnWidth(20)
    private String recipient;
    @ExcelProperty("手机号")
    @ColumnWidth(20)
    private String phoneNumber;
    @ExcelProperty("收件地址")
    @ColumnWidth(30)
    private String shippingAddress;
    @ExcelProperty("开票项目")
    @ColumnWidth(10)
    private String billingItems;
    @ExcelProperty("公司名称")
    @ColumnWidth(20)
    private String unitName;
    @ExcelProperty("识别号")
    @ColumnWidth(30)
    private String identifier;
    @ExcelProperty("注册地址及电话")
    @ColumnWidth(50)
    private String registeredAddressPhone;
    @ApiModelProperty("公司开户行")
    @ExcelProperty("公司开户行")
    @ColumnWidth(30)
    private String unitAccountName;
    @ExcelProperty("公司银行账号")
    @ColumnWidth(20)
    private String unitBankAccount;
}
