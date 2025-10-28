package com.dezhong.adx.rtb.manager.meiyue.res.bean;

import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.manager.meiyue.req.bean.MeiYueBannerReq;
import lombok.Data;

/**
 * @author by szl on 2023/3/24 12:04.
 */
@Data
public class MeiYueBidRes {
    /**
     * 与请求中的 imp id 对应
     */
    private String impId;
    /**
     * 出价，CPM,单位：分。竞价请求时必填
     */
    private Float price;
    /**
     * 广告主
     */
    private String adSource;
    /**
     * 竞价成功通知链接，该链接可能需要进行宏替 换。替换宏定义%%WIN_PRICE%%提供竞价成功价格
     */
    private String nurl;
    /**
     * 目标页 url，对于下载类广告为下载地址。链接中如果存在宏定义，请按附录中的宏定义说明进行替换
     */
    private String targetUrl;
    /**
     * 1 :跳转类，2 :下载类，3：广点通二次下载
     */
    private Integer actionType;
    /**
     * 应用直达链接
     */
    private String deepLink;
    /**
     * 当返回物料为 HTML 代码时存在，或者 js 广告填写 js 代码段
     */
    private String adm;
    /**
     * 广告位下载类时，应用信息
     */
    private MeiYueAppRes app;
    /**
     * 图片物料，广告为 splash , interstitial , banner 样式时必填
     */
    private MeiYueBannerRes banner;
    /**
     * 广告为 native 样式时必填
     */
    @JSONField(name = "native")
    private MeiYueNativeRes nativex;
    /**
     * 广告为 reward video 样式时必填
     */
    private MeiYueVideoRes video;
    /**
     * 事件监控，GET 请求，宏替换，详见附录
     */
    private MeiYueEventsRes events;
}
