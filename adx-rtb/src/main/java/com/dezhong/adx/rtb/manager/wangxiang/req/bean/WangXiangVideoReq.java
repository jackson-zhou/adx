package com.dezhong.adx.rtb.manager.wangxiang.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/12/28 15:02.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WangXiangVideoReq {
    /**
     * 广告位宽度
     */
    private Integer w;
    /**
     * 广告位高度
     */
    private Integer h;
    /**
     * 广告位所在位置，0-未知，1- Header，2- Footer，3- Sidebar，4- Full Screen
     */
    private Integer pos;
    /**
     * 如：video/mp4,video/x-flv,video/3gpp,video/x-msvideo
     * 等
     */
    private List<String> mimes;
    /**
     * 视频广告最长播放时长，单位是秒
     */
    private Integer maxduration;
    /**
     * 视频广告最短播放时长，单位是秒
     */
    private Integer minduration;
    /**
     * 扩展字段
     */
    private WangXiangVideoExtReq ext;
}
