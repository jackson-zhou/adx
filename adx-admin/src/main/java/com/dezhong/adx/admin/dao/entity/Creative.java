package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * 创意信息表(Creative)表实体类
 *
 * @author Szl
 * @since 2021-11-09 11:42:09
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_creative")
@EqualsAndHashCode(callSuper = true)
public class Creative extends Model<Creative> {
    /** 广告创意ID */
    @TableId
    private Integer creativeId;
    /**
     * 日期整型
     */
    private Integer timeHour;
    /** 创意名称 */
    private String creativeName;
    /** DSP创意ID， 保证DSP层级下的唯一性，作为竞价时的唯一创意ID */
    private String crid;
    /** 创意类型（广告位类型：1-开屏，2-信息流，3-插屏，4-Banner，5-激励视频） */
    private Integer creativeType;
    private Integer tpid;
    /** 创意md5 */
    private String crmd5;
    /** 渠道广告位ID */
    private Integer slotId;
    /** 所属DSP */
    private Integer dspId;
    /** DSP广告位ID */
    private Integer dspSlotId;
    /** 广告计划ID */
    private Integer planId;
    /** dp地址 */
    private String dpAddress;
    /** 创意设置 0-暂停 1-启动 2-删除 */
    private Integer creativeSet;
    /** 推广类型（必填，1:链接推广,2:应用推广,3:快应用推广，4deeplink 推广+应用下载） */
    private Integer contentType;
    /** 创意审核 - 0-未审核 1-已通过 2-未通过  */
    private Integer creativeStatus;
    /** 创意审核描述 */
    private String creativeDescribe;
    /** 统一审核状态  0:未审核，1审核通过，2审核不通过 3-部分通过 4-部分拒绝 */
    private Integer cert;
    /** 统一审核原因 */
    private String refuseReason;
    /** 落地页url (content_type为1、3时必填) */
    private String landingPage;
    /** 应用包名 (content_type为2时必填) */
    private String appPkg;
    /** 图片url (多张图片用","分隔) */
    private String imgUrl;
    /** 视频url */
    private String videoUrl;
    /** 视频大小 */
    private Long videoSize;
    /** 视频时长 */
    private Long duration;
    /** 图片宽度(多张图片用","分隔) */
    private String width;
    /** 图片高度(多张图片用","分隔) */
    private String height;
    /** 图片大小(多张图片用","分隔) */
    private String imgSize;
    /** 标题 */
    private String title;
    /** 文本描述 */
    private String textDesc;
    /** 品牌描述 */
    private String brand;
    /** 按钮描述 */
    private String button;
    /** 视频宽度 */
    private Integer videoWidth;
    /** 视频高度 */
    private Integer videoHeight;
    /** 视频文件类型 */
    private String videoType;
    /** 创意有效日期 */
    private String startTime;
    /** 创意有效日期 */
    private String endTime;
    /** 创意创建日期 默认为当前时间 */
    private String createTime;
    /** 创意最后修改时间 */
    private String lastUpdateTime;

    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    protected Serializable pkVal() {
        return this.creativeId;
    }
    }

