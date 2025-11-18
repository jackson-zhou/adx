package com.dezhong.adx.rtb.manager.fengfei.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2022/11/21 15:37.
 */
@Data
public class FengFeiAdRes {
    /**
     * 广告位 ID
     */
    private String adid;
    /**
     * 响应交易对象
     */
    private FengFeiBidDealRes biddeal;
    /**
     * 创意类型：1:静态创意 2:动态创意;
     */
    private Integer type;
    /**
     * 该广告形式类别 code。详见附属说明 - 4.1 广告形
     * 式类别
     */
    private String styletype;
    /**
     * 该广告形式 code。详见附属说明 - 4.1 广告形式类
     * 别
     */
    private String style;
    /**
     * 静态创意，type 为 1 时返回
     */
    private FengFeiCreativeRes creative;
    /**
     * 动态创意，type 为 2 时返回，
     */
    private String html;
    /**
     * 视频贴片，vast3 格式，type 为 2, 广告形式类别为
     * 贴片类时返回
     */
    private String vast;
    /**
     * 异步曝光监测地址数组。
     */
    private List<String> murls;
    /**
     * 异步点击监测地址数组。
     */
    private List<String> acurls;
    /**
     * 广告角标及 logo 对象
     */
    private FengFeiIconRes icon;
}
