package com.dezhong.adx.rtb.controller.fanwei.res.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/3/7 12:16.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FanWeiBidRes {
    /**
     * 0：web打开， 1：下载， 2： deeplink, 3: 小程序唤起
     */
    private Integer action;
    /**
     * 素材唯一id，此id在一次广告投放中与素材绑定，同一素材组合下唯一.
     */
    private String ad_id;
    /**
     * 竞价价格,单位分/CPM，实际成交价见价格宏
     */
    private Integer price;
    /**
     * deal ID，对应请求Deal中的一个. PD/PDB订单必须回复
     */
    private String deal;
    /**
     * 主素材宽,视图文本为视频width
     */
    private Integer width;
    /**
     * 主素材高,视图文本为视频height
     */
    private Integer height;
    /**
     * 竞价成功上报URL, 宏支持信息见2.5小节
     */
    private String win_notice;
    /**
     * 需要进行展现监控上报的url列表,宏支持见2.5小节
     */
    private List<String> imp_tracking;
    /**
     * 需要进行点击监控上报的url列表,宏支持见2.5小节
     */
    private List<String> click_tracking;
    /**
     * 可见性监控上报url.投放媒体是否支持需要联系运营确认,宏支持情况参考2.5章
     */
    private List<String> visibility_tracking;
    /**
     * 需要进行视频延迟曝光上报的url列表，字段定义见2.2.1.2
     */
    private List<FanWeiDelayImpRes> delay_tracking;
    /**
     * 需要进行dp唤起成功上报的url列表,宏支持见2.5小节，部分媒体不支持唤起成功回调
     */
    private List<String> dp_tracking;
    /**
     * 素材类型，见定义2.1.1.4定义
     */
    private Integer mr_type;
    /**
     * 非原生素材时使用，物料主URL,视图文本时为视频url
     */
    private String mr_src;
    /**
     * 见2.2
     */
    @JSONField(name = "native")
    private FanWeiNativeRes nativex;
    /**
     * 普通h5落地页(action=0); 下载链接 (action=1); universallink(action=2)
     */
    private String landing;
    /**
     * deeplink地址,存在时优先唤起，失败回退层landing打开落地链接
     */
    private String dp_url;
    /**
     * action行为是 下载/deeplink/微信小程序唤起时对[下载对象|app|微信小程序]的描述
     */
    private FanWeiAppDescRes app_desc;
    /**
     * 存在video素材时存在，原生素材中含有视频素材时也需要填写此字段
     */
    private Integer duration;
    /**
     * ext内容，用与宏替换支持数据，详情见2.5章系统宏一节
     */
    private String ext;
    /**
     * 标示投放来源, 默认归类为对接方(DSP)自己的投放, 若对接方(ADX)转卖, 请提供素材最终提供方的id表示, 只需要唯一即可
     */
    private Integer ad_source;
}
