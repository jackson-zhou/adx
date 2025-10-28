package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * 秒针过滤统计表(ReportSecondhand)表实体类
 *
 * @author Szl
 * @since 2022-08-11 16:42:52
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_report_secondhand")
@EqualsAndHashCode(callSuper = true)
public class ReportSecondhand extends Model<ReportSecondhand> {
    /** 唯一id */
    @TableId
    private Integer secondHandId;
    /** 数据对应的上报请求时间(小时) */
    private Integer timeHour;
    /** 渠道编号 */
    private Integer channelId;
    /** 渠道广告编号 */
    private Integer slotId;
    /** 预算编号 */
    private Integer dspId;
    /** 预算广告位编号 */
    private Integer dspSlotId;
    /** 秒针过滤数量 */
    private Integer numberFilters;
    /** 请求总量 */
    private Integer reqTotal;
    /** 接口调用总量 */
    private Integer interfaceTotal;
    /** 过滤百分比 */
    private String filterPercentage;
    /** 标记 */
    private Integer mark;

    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    protected Serializable pkVal() {
        return this.secondHandId;
    }
    }

