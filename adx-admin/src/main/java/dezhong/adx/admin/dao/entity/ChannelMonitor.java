package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.math.BigDecimal;

/**
 * web_channel_monitor
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_channel_monitor")
@EqualsAndHashCode(callSuper = true)
public class ChannelMonitor extends Model<ChannelMonitor> {
    /**
     * 投放链接编号
     */
    @TableId
    private Integer monitorId;

    /**
     * 渠道编号
     */
    private Integer channelId;

    private Integer dspId;

    /**
     * DSP投放链接编号
     */
    private Integer linkId;

    /**
     * 名称
     */
    private String monitorName;

    /**
     * 展示监测链接
     */
    private String showUrl;

    /**
     * 点击监测链接
     */
    private String clkUrl;

    private String remark;

    private Integer isDelete;

    /** 投放单价 */
    private BigDecimal unitPrice;

    /** 扩展参数 */
    private String ext;


    /**
     * 创建时间
     */
    private String createTime;

    /**
     * 修改时间
     */
    private String updateTime;

    private static final long serialVersionUID = 1L;
}
