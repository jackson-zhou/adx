package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;
import java.util.Date;

/**
 * 角色信息表(SysRole)表实体类
 *
 * @author cjf
 * @since 2021-07-14 15:41:21
 */

@Data
@Builder
@TableName("web_sys_role")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SysRole extends Model<SysRole> {
    //角色ID
    @TableId
    private Integer roleId;
    //角色名称
    private String roleName;
    //角色权限字符串
    private String roleKey;
    //角色状态（0停用 1正常）
    private Object roleStatus;
    //角色类型，1:运营端,2:DSP端,3:渠道端
    private Integer roleType;
    //创建者
    private Integer createBy;
    //创建时间
    private Date createTime;
    //更新者
    private Integer updateBy;
    //修改时间
    private Date updateTime;
    //备注
    private String remark;


    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    protected Serializable pkVal() {
        return this.roleId;
    }
}
