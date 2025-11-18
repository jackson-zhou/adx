package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.math.BigInteger;
import java.util.Date;

/**
 * 应用信息(AppInfo)表实体类
 *
 * @author cjf
 * @since 2021-08-04 15:13:14
 */

@Data
@Builder
@TableName("web_app_info")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AppInfo extends Model<AppInfo> {
    /**
     * app 编号
     */
    @TableId
    private Integer appId;
    /**
     * 渠道编号
     */
    private Integer channelId;
    /**
     * 应用类型：1 为 Android，2 为 ios
     */
    private Integer appType;
    /**
     * Android apk 包下载地址或 ios iTunes 链接
     */
    private String appUrl;
    /**
     * 应用名称
     */
    private String appName;
    /**
     * 应用包名
     */
    private String appBundle;
    /**
     * 应用描述
     */
    private String appDesc;
    /**
     * 应用的一级分类
     */
    private Integer cat;
    /**
     * 应用的二级分类
     */
    private Integer secondCat;
    /**
     * app 状态,0 启用，1 禁用
     */
    private Integer isEnable;
    /**
     * app描述活跃度
     */
    private String appDau;
    /**
     * 审核不通过原因
     */
    private String auditDesc;
    /**
     * 热度排序
     */
    private BigInteger onTheOrder;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 修改时间
     */
    private Date updateTime;

}
