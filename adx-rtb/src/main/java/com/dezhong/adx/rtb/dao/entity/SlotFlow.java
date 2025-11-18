package com.dezhong.adx.rtb.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.util.Date;

/**
 * 广告位流量配置(WebSlotFlow)表实体类
 *
 * @author makejava
 * @since 2021-04-05 17:29:45
 */

@Data
@Builder
@TableName("web_slot_flow")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SlotFlow extends Model<SlotFlow> {
    //广告位编号
    private Integer slotId;
    //DSP 广告位编号
    private Integer dspSlotId;
    //流量值
    private Integer flowSize;
    //秒针过滤流量值
    private Integer rtaStatus;
    //创建时间
    private Date createTime;
    //修改时间
    private Date updateTime;
}
