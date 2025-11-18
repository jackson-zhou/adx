package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;
import java.util.List;

/**
 * 菜单权限表(SysMenu)表实体类
 *
 * @author cjf
 * @since 2021-07-14 15:40:08
 */

@Data
@Builder
@TableName("web_sys_menu")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SysMenu extends Model<SysMenu> {
    //菜单ID
    private Integer menuId;
    //菜单名称
    private String menuName;
    //父菜单ID
    private Integer parentId;
    //显示顺序
    private Integer orderNum;
    //路由地址
    private String path;
    //组件路径
    private String component;
    //是否为外链（0是 1否）
    private Integer isFrame;
    //是否缓存（0缓存 1不缓存）
    private Integer isCache;
    //菜单类型（M目录 C菜单 F按钮）
    private String menuType;
    //菜单状态（0显示 1隐藏）
    private Integer visible;
    //菜单状态（0正常 1停用）
    private Integer menuStatus;
    //权限标识(多个用逗号分隔，如：user:list,user:create)
    private String perms;
    //菜单图标
    private String icon;
    //创建者
    private Integer createBy;
    //创建时间
    private String createTime;
    //更新者
    private Integer updateBy;
    //修改时间
    private String updateTime;
    //备注
    private String remark;

    private List<SysMenu> children;


    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    protected Serializable pkVal() {
        return this.menuId;
    }
}
