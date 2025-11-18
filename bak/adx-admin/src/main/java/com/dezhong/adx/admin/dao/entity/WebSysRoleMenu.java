package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * 角色和菜单关联表(WebSysRoleMenu)��ʵ����
 *
 * @author makejava
 * @since 2022-11-02 19:43:46
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_sys_role_menu")
@EqualsAndHashCode(callSuper = true)
public class WebSysRoleMenu extends Model<WebSysRoleMenu> {
    /** 角色ID */
    private Long roleId;
    /** 菜单ID */
    private Long menuId;

    /**
     *
     *
     * @return
     */
    @Override
    protected Serializable pkVal() {
        return this.roleId;
    }
}

