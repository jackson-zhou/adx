package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * 创意审核表(CreativeVerify)表实体类
 *
 * @author cjf
 * @since 2021-10-31 18:32:24
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_creative_verify")
@EqualsAndHashCode(callSuper = true)
public class CreativeVerify extends Model<CreativeVerify> {
    /** 审核ID */
    @TableId
    private Integer verifyId;
    /** 广告创意ID */
    private Integer creativeId;
    /** adx ID */
    private Integer channelId;
    /** 审核状态 - 0待审核,1审核通过,2审核不通过,3待上传' */
    private Integer channelVerifyStatus;
    /** 审核信息(审核失败原因) */
    private String verifyMsg;
    /** 审核时间 */
    private String verifyTime;
    /** 创意创建日期 默认为当前时间 */
    private String createTime;
    /** 创意最后修改时间 */
    private String lastUpdateTime;

    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    protected Serializable pkVal() {
        return this.verifyId;
    }
    }

