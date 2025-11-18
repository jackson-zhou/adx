package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * (UserDsp)表实体类
 *
 * @author cjf
 * @since 2021-04-19 11:55:05
 */

@Data
@Builder
@TableName("web_user_dsp")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserDsp extends Model<UserDsp> {
    //dsp编号
    @TableId
    private Integer dspId;
    //账号编号
    private Integer accountId;
    //dsp名称
    private String dspName;
    //dps类型
    private Integer dspType;
    //QPS阀值
    private Integer dspThreshold;

    //账号状态
    private Integer isEnable;

    //@ApiModelProperty("公司名称")
    private String companyName;

//    @ApiModelProperty("联系人")
    private String contactPerson;

//    @ApiModelProperty("联系电话")
    private String contactPhone;

//    @ApiModelProperty("联系邮箱")
    private String contactEmail;

//    @ApiModelProperty("包含预算")
    private String budget;

//    @ApiModelProperty("请求地址")
    private String bidUrl;

//    @ApiModelProperty("价格密钥")
    private String ekey;

//    @ApiModelProperty("价格宏")
    private String priceMacro;
    //创建时间
    private String createTime;
    //自定义排序
    private Integer sort;
    //热度排序
    private BigInteger onTheOrder;
    // 是否启动域名替换 0 不替换，1 替换
    private Integer replaceDomainStatus;
    // 替换主域名功能
    private String primaryDomainName;
    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    protected Serializable pkVal() {
        return this.dspId;
    }
    }
