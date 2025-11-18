package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * (WebDauSlotDsp)
 *
 * @author makejava
 * @since 2022-12-01 22:12:48
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_dau_slot_dsp")
@EqualsAndHashCode(callSuper = true)
public class WebDauSlotDsp extends Model<WebDauSlotDsp> {
    /** dau ID 唯一的 */
    private Integer dauId;
    /** dsp 广告位 ID  */
    private Integer dspSlotId;
    /** 默认0   1 删除 */
    private Integer status;
    /** 默认0   DSP ID */
    private Integer dspId;
    /** dau共享比例。 */
    private Integer dauProportion;
    /** dau共享比例数值。 */
    private Long dauProportionNum;
    /** */
    private Integer dauProportionSet;
}

