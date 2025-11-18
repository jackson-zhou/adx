package com.dezhong.adx.rtb.bean;

import lombok.Data;

/**
 * @author by wenfang.shen on 2023/1/9
 */
@Data
public class CounterFillUser {
    private String userId;
    private Integer dspId;
    private Integer dspSlotId;

    public CounterFillUser(Integer dspId, Integer dspSlotId, String userId) {
        this.dspId = dspId;
        this.dspSlotId = dspSlotId;
        this.userId = userId;
    }
}
