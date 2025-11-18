package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * (ReportFinance)表实体类
 *
 * @author szl
 * @since 2023-08-10 10:37:22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_report_finance")
@EqualsAndHashCode(callSuper = true)
public class ReportFinance extends Model<ReportFinance> {
    /** 唯一编号 */
    @TableId
    private Integer reportId;
    /** 公司名称 */
    private String corporateName;
    /** 生成日期 */
    private Integer timeHour;
    /** 账单金额 */
    private BigInteger billAmount;
    /** 未出金额 */
    private BigInteger outstandingAmount;
    /** 是否到票：（0-是，1-否） */
    private Integer isTicket;
    /** 是否支付：（0-是，1-否） */
    private Integer isPayment;
    /** 支付日期 */
    private Integer paymentDate;
    /** 付款主体 */
    private Integer subjectId;
    /** 发票日期 */
    private Integer invoiceDate;
    /** 发票号码 */
    private String invoiceNumber;
    /** 发票内容：（0-信息服务费，1-广告发布费，2-技术服务费，3-其他费用） */
    private Integer invoiceContent;
    /** 付款金额 */
    private BigInteger payment;
    /** 发票金额 */
    private BigInteger invoiceValue;
    /** 业务月份 */
    private Integer businessMonth;
    /** 备注 */
    private String remark;

    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    protected Serializable pkVal() {
        return this.reportId;
    }
    }

