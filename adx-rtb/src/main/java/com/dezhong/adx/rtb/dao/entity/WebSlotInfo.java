package com.dezhong.adx.rtb.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 * 广告位信息(WebSlotInfo)
 *
 * @author makejava
 * @since 2022-06-06 21:10:50
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_slot_info")
@EqualsAndHashCode(callSuper = true)
public class WebSlotInfo extends Model<WebSlotInfo> {
    /** 广告位编号 */
    private Integer slotId;
    /** 应用编号 */
    private Integer appId;
    /** 渠道编号 */
    private Integer channelId;
    /** 广告位类型编号 */
    private Integer slotTypeId;
    /** 广告名称 */
    private String slotName;
    /** 广告位简介 */
    private String slotDesc;
    /** 广告位状态：0-已审核，1-未通过， 2未审核 */
    private Integer isEnable;
    /** 是否测试状态：0-否，1-是 */
    private Integer isTest;
    /** 广告位类型：1-开屏，2-信息流，3-插屏，4-Banner，5-激励视频，6-信息流视频 */
    private Integer slotType;
    /** 广告尺寸 */
    private Integer sizeId;
    /** 自定义广告尺寸大小 */
    private String customizeSize;
    /** 广告访问量 */
    private String slotPv;
    /** 广告计费方式 0-CPM ,1-CPD ,2-CPA */
    private Integer billingType;
    /** 广告结算方式 0-固价 ，1-分成，2-RTB竞价 */
    private Integer settlementType;
    /** 广告低价 */
    private Integer lowPrice;
    /** 是否支持dp上报 */
    private Integer isDp;
    /** 是否支持下载 */
    private Integer isDownload;
    /** 预算类型(1-滴滴、2-百度、3-360) */
    private String budget;
    /** 广告截图图片路径 */
    private String imageUrl;
    /** 未通过描述备注 */
    private String reason;
    /** 热度排序 */
    private Long onTheOrder;
    /** 创建时间 */
    private String createTime;
    /** 修改时间 */
    private String updateTime;
    /** 映射渠道广告位Id */
    private String mapSlotId;
    /** 渠道广告位扩展信息 */
    private String slotExt;

}

