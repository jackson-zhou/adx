package com.dezhong.adx.rtb.manager.paijin.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/10/13 17:15.
 */
@Data
public class PaiJinAdControlRes {
    /**
     * 广告时长，从广告渲染成功并对用户可见起算，单位:毫秒
     */
    private Long duration;
    /**
     * 仅离线广告有效，广告有效性的起始时间，单位:毫秒
     */
    private Long startTimeInMills;
    /**
     * 仅离线广告有效，广告有效性的截止时间，单位:毫秒
     */
    private Long endTimeInMills;
}
