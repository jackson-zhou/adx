package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * 合同表(ContractForm)表实体类
 *
 * @author Szl
 * @since 2022-08-19 11:15:12
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_contract_form")
@EqualsAndHashCode(callSuper = true)
public class ContractForm extends Model<ContractForm> {
    /** 唯一编号 */
    @TableId
    private Integer contractId;
    /** 文件路径，多个以逗号隔开 */
    private String contractUrls;
    /** 备注描述 */
    @TableField("`describe`")
    private String describe;
    /** 合同方（1：上游、2：下游） */
    private Integer contractor;
    /** 合同主体 */
    private String contractSubject;
    /** 合同类型（1:CPM,2:CPD,3:CPA） */
    private String contractType;
    /** 公司名称 */
    private String companyName;
    /** 签订单位 */
    private String nit;
    /** 有效日期 */
    private Integer effectiveDate;
    /** 截止日期 */
    private Integer expirationDate;

    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    protected Serializable pkVal() {
        return this.contractId;
    }
    }

