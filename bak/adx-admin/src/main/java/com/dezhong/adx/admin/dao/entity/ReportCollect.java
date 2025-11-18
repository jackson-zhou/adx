package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * (ReportCollect)表实体类
 *
 * @author Szl
 * @since 2022-03-17 11:53:04
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_report_collect")
@EqualsAndHashCode(callSuper = true)
public class ReportCollect extends Model<ReportCollect> {
    /**
     * 唯一编号
     */
    @TableId
    private Integer reportId;
    /**
     * 创建日期
     */
    private Integer dateCreated;
    /**
     * 日期时间
     */
    private Integer reportDate;
    /**
     * 渠道编号
     */
    private Integer channelId;
    /**
     * 结算方式(1:CPM,2:CPC3:CPD)
     */
    private Integer settleWay;
    /**
     * 结算展示
     */
    private Integer alreadyShowSmt;
    /**
     * 结算点击
     */
    private Integer alreadyClkSmt;
    /**
     * 结算支出
     */
    private BigInteger alreadyExpenses;
    /**
     * 待结展示量
     */
    private Integer awaitShowSmt;
    /**
     * 待结点击量
     */
    private Integer awaitClkSmt;
    /**
     * 待结支出
     */
    private BigInteger awaitExpenses;
    /**
     * 票据的路径/多个由逗号分割
     */
    private String ticketUrl;
    /**
     * 是否展示（0-已展示，1-未展示）
     */
    private Integer isShow;
    /**
     * 快递单号
     */
    private String odd;
    /**
     * 是否结算（0-已付款，1-不通过，2-待审核/审核中，3-待提现/申请提现）
     */
    private Integer isAccount;
    /**
     * 备注
     */
    private String remark;
    /**
     * 最后操作者名称
     */
    private String setShowName;
    /**
     * 最后操作者时间
     */
    private String setShowTime;
    /**
     * 明细ID
     */
    private String detailId;
    /**
     * 创建时间
     */
    private String createTime;
    /**
     * 修改时间
     */
    private String updateTime;
}

