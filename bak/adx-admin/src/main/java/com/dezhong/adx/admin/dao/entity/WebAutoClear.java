package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * 收入自动结算表。 表里的DSP广告位所对应的渠道广告位都会被自动结算。
注意： income 为真实金额乘以1000万。(WebAutoClear)
 *
 * @author makejava
 * @since 2022-06-23 16:47:43
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_auto_clear")
@EqualsAndHashCode(callSuper = true)
public class WebAutoClear extends Model<WebAutoClear> {
    /** 要计算自动计算支出的时间 */
    private String reportDate;
    /** DSP ID */
    private Integer dspId;
    /** DSP 广告位ID */
    private Integer dspSlotId;
    /** 广告位总展示数 */
    private Integer showSmt;
    /** 点击数 */
    private Integer clkSmt;
    /** DSP广告位总收入 */
    private Long income;
    /** 创建时间 */
    private String createTime;
    /** 最后操作人 */
    private String handlers;
    /** 最后更新时间 */
    private String updateTime;

}

