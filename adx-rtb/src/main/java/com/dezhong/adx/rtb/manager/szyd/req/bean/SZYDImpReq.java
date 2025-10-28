package com.dezhong.adx.rtb.manager.szyd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/1/3 9:34.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SZYDImpReq {
    /**
     * 曝光标识 ID，只在多次曝光有意义，媒体⽣成，请确保全局唯⼀
     */
    private String id;
    /**
     * ⼴告代码位
     */
    private String tagid;
    /**
     * "⼴告位类型，不填表⽰类型由⼴告位中信息表⽰， 1 开屏 2 插屏 3 横幅 4 原
     * ⽣ 5 激励视频 6 全屏视频 7 品牌元素视频 8 sdk⼴告"
     */
    private Integer style;
    /**
     * 是否需要返回 https，0不需要，1 需要，默认为 0
     */
    private Integer secure;
    /**
     * 扩展信息，查看 Imp ext对象
     */
    private Object ext;
    /**
     * "底价，单位 分/CPM
     * 采⽤ RTB 模式需要传⼊正整数的底价，不传或传 0代表⾮ RTB 模式"
     */
    private Integer bidfloor;
    /**
     * ⼴告位宽
     */
    private Integer width;
    /**
     * ⼴告位⾼
     */
    private Integer height;
    /**
     * 是否⽀持唤醒⼴告主 App，1 代表⽀持，0 代表不⽀持
     */
    private Integer deeplink;
    /**
     * iOS 流量使⽤，在 is_deeplink 为 1 时有效如需返回 Universal Link时传 1，否则不传
     */
    private Integer ul;
}
