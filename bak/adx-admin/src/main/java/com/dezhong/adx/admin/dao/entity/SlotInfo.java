package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigInteger;

/**
 * 广告位信息(SlotInfo)表实体类
 *
 * @author cjf
 * @since 2021-04-19 11:55:10
 */

@Data
@Builder
@TableName("web_slot_info")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SlotInfo extends Model<SlotInfo> {

    @TableId
    private Integer id;

    //广告位编号
    //@TableId(type = IdType.INPUT)
    private Integer slotId;
    //应用编号
    private Integer appId;
    //渠道编号
    private Integer channelId;
    //广告位编号
    private Integer slotTypeId;
    //应用名称
    private String slotName;
    //广告位简介
    private String slotDesc;
    //广告位状态：0-正常，1-禁用
    private Object isEnable;
    //是否测试状态：0-是，1-否
    private Object isTest;
    //广告位类型：1-开屏，2-信息流，3-插屏，4-Banner，5-激励视频
    private String slotType;
    //广告尺寸
    private Integer sizeId;
    //自定义广告尺寸大小
    private String customizeSize;
    //广告访问量
    private String slotPv;
    //广告计费方式(0-CPM, 1-CPD, 2-CPA)
    private Integer billingType;
    //广告结算方式(0-固价,1-分成,2-RTB竞价)
    private Integer settlementType;
    //广告低价
    private Double lowPrice;
    //是否支持dp上报 0-是，1-否
    private Object isDp;
    //是否支持下载 0-是，1-否
    private Object isDownload;
    //预算类型
    private String budget;
    //广告截图上传路径
    private String imageUrl;
    //审核描述  备注
    private String reason;
    //热度排序
    private BigInteger onTheOrder;
    //创建时间
    private String createTime;
    //修改时间
    private String updateTime;

    private String mapSlotId;

    private Integer isDeleted;
}
