package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * 渠道用户信息(UserChannel)表实体类
 *
 * @author cjf
 * @since 2021-04-19 11:55:09
 */

@Data
@Builder
@TableName("web_user_channel")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserChannel extends Model<UserChannel> {
    //渠道编号
    @TableId
    private Integer channelId;
    //账号编号
    private Integer accountId;
    //密钥
    private String ekey;
    //uri
    private String uri;
    //宏参数
    private String macroParams;
    //渠道名称
    private String channelName;
    //账号性质，1：企业，2：个人
    private Integer accountNature;
    //公司名称
    private String companyName;
    //联系人姓名
    private String contactName;
    //联系人电话
    private String contactPhone;
    //渠道类型，1：cpm
    private Integer channelType;
    //图片路径
    private String imageUrl;
    //预留给渠道人回扣
    private String taxPoint;
    //热度排序
    private BigInteger onTheOrder;
    //开户民
    private String bankName;
    //开户行
    private String bank;
    //银行账号
    private String bankAccount;
    //主体名称：提供编号
    private Integer subjectId;
    //渠道主体
    private Integer channelSubject;
}
