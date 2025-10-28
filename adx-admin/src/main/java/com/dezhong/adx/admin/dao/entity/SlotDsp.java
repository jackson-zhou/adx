package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

/**
 * DSP 广告位信息(WebSlotDsp)表实体类
 *
 * @author makejava
 * @since 2021-04-05 17:29:43
 */

@Data
@Builder
@TableName("web_slot_dsp")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SlotDsp extends Model<SlotDsp> {
    //DSP 广告位编号
    @TableId
    private Integer dspSlotId;
    //DSP 编号
    private Integer dspId;
    //广告位编号
    private Integer slotTypeId;
    //应用名称
    private String dspSlotName;
    //应用名称
    private String dspSlotCode;
    //应用名称
    private String dspSlotExt;
    //广告预算类型
    private Integer billingType;
    //合租模式
    private Integer settlementType;
    //CMD价格
    private Double cpmPrice;
    //QSP最大值
    private Integer maxQps;
    //DSP状态 0开启1停用
    private Integer isEnable;
    //DSP 上游预算
    private String budget;
    //DSP 应用名称
    private String appName;
    //DSP 应用包名
    private String appBundle;
    //DSP 应用版本
    private String appVer;
    //热度排序
    private BigInteger onTheOrder;
    //路由地址
    private String routeAddress;
    //创建时间
    private Date createTime;
    //修改时间
    private Date updateTime;
    //设备类型 1 Android 2 IOS 3 鸿蒙 4 其他
    private Integer appType;
    //备注
    private String remark;
    // 限制流量的类型 1 展示 2 请求
    private Integer flowType;
    // 流量值
    private Integer flowSize;
    // 标签
    private String tag;
    // 主体id（用于区分属于那个广告主的预算id）
    private Integer subjectId;

    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    protected Serializable pkVal() {
        return this.dspSlotId;
    }
}
