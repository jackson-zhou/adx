package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * 用户和角色关联表(SysUserRole)表实体类
 *
 * @author Szl
 * @since 2021-12-01 17:47:00
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_sys_user_role")
@EqualsAndHashCode(callSuper = true)
public class SysUserRole extends Model<SysUserRole> {
    /** 用户ID */
    private Long accountId;
    /** 角色ID */
    private Long roleId;

    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    protected Serializable pkVal() {
        return this.accountId;
    }

}

