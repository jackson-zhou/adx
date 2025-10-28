package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * (SubjectInfo)表实体类
 *
 * @author makejava
 * @since 2022-11-24 16:55:30
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_subject_info")
@EqualsAndHashCode(callSuper = true)
public class SubjectInfo extends Model<SubjectInfo> {
    /** 主体唯一编号 */
    @TableId
    private Integer subjectId;
    /** 主题名称 */
    private String subjectName;
    /** 收件人 */
    private String recipient;
    /** 手机号 */
    private String phoneNumber;
    /** 收件地址 */
    private String shippingAddress;
    /** 开票项目 */
    private String billingItems;
    /** 公司名称 */
    private String unitName;
    /** 识别号 */
    private String identifier;
    /** 注册地址及电话 */
    private String registeredAddressPhone;
    /** 公司开户行 */
    private String unitAccountName;
    /** 公司银行账号 */
    private String unitBankAccount;
    /** 主题类型（1：结算主体，2：广告主主体，3：渠道主体, 4: 发票主体） */
    private Integer subjectType;
    /** 此字段用于区分渠道添加后对应的信息 */
    private Integer channelSubject;
    /** 公司签约主体信息 */
    private Integer contractingPartyId;

    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    protected Serializable pkVal() {
        return this.subjectId;
    }
    }

