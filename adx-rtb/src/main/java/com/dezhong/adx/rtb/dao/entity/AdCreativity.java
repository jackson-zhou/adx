package com.dezhong.adx.rtb.dao.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.util.List;

/**
 * @author Szl
 * @date 2022/6/13 18:28
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_idea")
@EqualsAndHashCode(callSuper = true)
public class AdCreativity extends Model<AdCreativity> {
    /**
     * 创意ID
     */
    @TableId
    private Integer ideaId;
    /**
     * DSP ID
     */
    private Integer dspId;

    /**
     * DSP 广告位 ID
     */
    private Integer dspSlotId;

    /**
     * 任务ID
     */
    private String taskId;
    /**
     * 图片url (多张图片用","分隔)
     */
    private String imgUrl;
    /**
     * 创意类型（广告位类型：1-banner，2-开屏，3-插屏，4-原生，5-激励视频）
     */
    private Integer ideaType;
    /**
     * 创建时间
     */
    private String createTime;
    /**
     * 修改时间
     */
    private String lastUpdateTime;
    /**
     * 状态    1  开启   2 禁用
     */
    private String ideaStatus;
    /**
     * 落地页
     */
    private String landingPage;
    /**
     * DP地址
     */
    private String dpAddress;
    /**
     * 创意形式  1  图片  2 视频
     */
    private Integer ideaStyle;

    /**
     * 标题（开屏，插屏没有）
     */
    private String ideaTitle;
    /**
     * 描述（开屏，插屏没有）
     */
    private String ideaDesc;
    /**
     * URL 链接（多个链接逗号分割）
     */
    private String linkUrl;

    /**
     * 回调地址，比如曝光，点击
     */
    private String callbackUrl;
    /**
     * 素材宽度
     */
    private Integer width;
    /**
     * 素材高度
     */
    private Integer height;
    /**
     * 视频宽度
     */
    private Integer video_width;
    /**
     * 视频高度
     */
    private Integer video_height;

    @TableField(exist=false)
    private List<String> imgUrlList;

}
