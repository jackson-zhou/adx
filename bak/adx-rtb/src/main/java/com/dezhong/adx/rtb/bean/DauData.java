package com.dezhong.adx.rtb.bean;

import lombok.Data;

/**
 * @author by wenfang.shen on 2022/12/13
 */
@Data
public class DauData {
    //渠道广告位编号
    private Integer slotId;

    //DSP 广告位编号
    private Integer dspSlotId;

    //用户id
    private String userId;

    public DauData(Integer slotId, Integer dspSlotId, String userId) {
        this.slotId = slotId;
        this.dspSlotId = dspSlotId;
        this.userId = userId;
    }
}
