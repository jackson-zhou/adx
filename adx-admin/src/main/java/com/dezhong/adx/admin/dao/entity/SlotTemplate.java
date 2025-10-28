package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * 广告位模板规格(SlotTemplate)表实体类
 *
 * @author cjf
 * @since 2021-10-28 12:08:58
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_slot_template")
@EqualsAndHashCode(callSuper = true)
public class SlotTemplate extends Model<SlotTemplate> {
    /** 模板ID */
    @TableId
    private Integer tpid;
    /** 渠道广告位ID */
    private Integer slotId;
    /** 渠道编号，如果渠道需要审核就会添加 */
    private Integer channelId;
    /** 文案数量 */
    private Integer textNum;
    /** 文案类型，title/desc/brand，多种类型用逗号分隔 */
    private String textType;
    /** 文字数量(多文用英文逗号隔开，如：100,200,50) */
    private String textSize;
    /** 图片数量 */
    private Integer imgNum;
    /** 图片规格(多个规格用英文逗号隔开，如：300x400,450x500) */
    private String imgStandard;
    /** 图片大小(多图用英文逗号隔开，如：100,80),单位默认KB,不需要保存单位 */
    private String imgSize;
    /** 图片后缀(多图用英文逗号隔开，如：jpg,png),后缀名统一小写 */
    private String imgSuffix;
    /** 图片分辨率比例：(1:1) */
    private String imgProportion;
    /** 视频长度(如：15),单位默认s,不需要保存单位 */
    private Integer videoDuration;
    /** 视频规格(如：1280x720) */
    private String videoStandard;
    /** 视频大小(如：1024),单位默认KB,不需要保存单位 */
    private String videoSize;
    /** 视频后缀(如mp4),后缀名统一小写 */
    private String videoSuffix;
    /** 视频帧分辨率比例:(16:9) */
    private String videoProportion;
    /** 状态：0(禁用)1(启用) */
    private Integer status;
    /** 创建时间 */
    private String createTime;

    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    protected Serializable pkVal() {
        return this.tpid;
    }
    }

