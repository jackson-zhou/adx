package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
/**
 * 记录点击请求链接坐标信息宏替换的次数(WebCoordDefine)
 *
 * @author makejava
 * @since 2022-06-01 16:37:27
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_coord_define")
@EqualsAndHashCode(callSuper = true)
public class WebCoordDefine extends Model<WebCoordDefine> {
    /** 数据上报的时间 */
    private Integer timeHour;
    /** 渠道编号 */
    private Integer channelId;
    /** DSP编号 */
    private Integer dspId;
    /** 渠道广告位编号 */
    private Integer slotId;
    /** DSP广告位编号 */
    private Integer dspSlotId;
    /** 广告实际宽度 */
    private Double sw;
    /** 广告实际高度 */
    private Double sh;
    /** 用户按下横坐标替换次数 */
    private Integer downX;
    /** 用户按下纵坐标替换次数 */
    private Integer downY;
    /** 用户抬起横坐标替换次数 */
    private Integer upX;
    /** 用户抬起纵坐标替换次数 */
    private Integer upY;
    /** 状态标记 0 表示未合并  1 已合并 */
    private Integer mark;
    /** 有效点击量 */
    private Integer uniClkSmt;
    /** 时间戳替换次数 */
    private Integer ts;

    /** 毫秒级时间戳替换次数 */
    private Integer tss;
}

