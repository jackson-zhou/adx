package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.util.Date;

/**
 * 账号表(WebUserAccount)表实体类
 *
 * @author cjf
 * @since 2021-04-18 21:40:54
 */

@Data
@Builder
@TableName("web_user_account")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserAccount extends Model<UserAccount> {
    /** 账号编号 */
    @TableId
    private Integer accountId;
    /** 账户 */
    private String account;
    /** 账号名称 */
    private String accountName;
    /** 登录密码 */
    private String password;
    /** 账号类型，0表示内部账户(如技术人员、运营等)，1外部账户（如渠道）,2表示外部账户(如DSP) */
    private Integer accountType;
    /** 邮箱 */
    private String mailbox;
    /** 账号状态, 0为正常1禁用 */
    private Integer isEnable;
    /** 创建时间 */
    private Date createTime;
    /** 修改时间 */
    private Date updateTime;

}

