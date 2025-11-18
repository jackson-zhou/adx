package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * 主体汇总报表(SubjectCollect)表实体类
 *
 * @author szl
 * @since 2023-07-24 14:03:37
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_subject_collect")
@EqualsAndHashCode(callSuper = true)
public class SubjectCollect extends Model<SubjectCollect> {
    /** 唯一编号 */
    @TableId
    private Integer reportId;
    /** 生成日期 */
    private Integer timeHour;
    /** 预算id */
    private Integer dspId;
    /** 主体id */
    private Integer subjectId;
    /** 有效展示数 */
    private Integer uniShowSmt;
    /** 有效点击量 */
    private Integer uniClkSmt;
    /** 待计算收入 */
    private Long awaitIncome;
    /** 已结算收入 */
    private Long alreadyIncome;
    /** 发票金额 */
    private Long invoicingIncome;
    /** 发票主体 */
    private Integer invoicingSubject;
    /** 是否开票（0：是，1：否） */
    private Integer isInvoicing;
    /** 回款日期 */
    private Integer paymentDate;
    /** 备注 */
    private String remark;
    /** 财务是否确认次订单（0：是，1：否） */
    private Integer isConfirm;
    /** 结算状态：（0：已结算，1：部分结算，2：未结算） */
    private Integer collectStatus;
    /** 发票类型：（0：信息服务费，1：广告发布费，2：技术服务费） */
    private Integer invoiceType;
    /** 广告主主体曾用名 */
    private String formerName;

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

