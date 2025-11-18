package com.dezhong.adx.rtb.manager.tianzao.req.bean;

import lombok.Builder;
import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/9
 */
@Data
@Builder
public class TianZaoAdSlotReqBean {
    /*	Required	广告类型，横幅=1(1);信息流=2(4);开屏广告=3(5);插屏=4(4);视频=5(5);激励视频=6(5) */
    private Integer adType;
    /*	Required	广告展现位置:顶部=1;底部=2;信息流内=3;中部=4;全屏=5 */
    private Integer position;
    /*	Optional	可接受的创意类型:文字=1;静态图片=2;图文=3 「我们没有」*/
    private Integer acceptedCreativeTypes;
    /*	Optional	支持的创意交互类型:使用浏览器打开=1;应用内打开=2;下载应用=3 「我们没有」*/
    private Integer acceptedInteractionType;
    /*	Required	宽度，单位像素 */
    private Integer width;
    /*	Required	高度，单位像素 */
    private Integer height;
}
