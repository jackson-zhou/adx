package com.dezhong.adx.rtb.manager.yien.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/10/04 13:00
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YiEnAdSlotReq {
    /**
     * 广告类型，横幅=1;信息流=2;开屏广告=3;插屏=4;视频=5;激励视频=6
     */
    private Integer adType;
    /**
     * 广告展现位置:顶部=1;底部=2;信息流内=3;中部=4;全屏=5
     */
    private Integer position;
    /**
     * 可接受的创意类型:文字=1;静态图片=2;图文=3
     */
    private Integer acceptedCreativeTypes;
    /**
     * 支持的创意交互类型:使用浏览器打开=1;应用内打开=2;下载应用
     * =3
     */
    private Integer acceptedInteractionType;
    /**
     * 宽度，单位像素
     */
    private Integer width;
    /**
     * 高度，单位像素
     */
    private Integer height;
}
