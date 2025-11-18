package com.dezhong.adx.rtb.manager.zyyd.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/06/18.
 */
@Data
public class ZyydEventImpRes {

    /** 视频播放相关事件类型，⻅见附录视频播放事件
     * 0	播放开始
     * 1	四分之一
     * 2	二分之一
     * 3	四分之三
     * 4	播放完成
     * 5	用户暂停播放
     * 6	用户退出播放
     * */
    private Integer event;
    /** 视频播放相关事件的监控地址 */
    private List<String> imp;
}
