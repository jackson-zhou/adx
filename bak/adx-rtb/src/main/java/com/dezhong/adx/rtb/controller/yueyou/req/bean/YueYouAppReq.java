package com.dezhong.adx.rtb.controller.yueyou.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/25 16:54.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YueYouAppReq {
    /**
     * App 名称
     */
    private String name;
    /**
     * 应用版本号
     */
    private String ver;
    /**
     * APP 分发渠道号 例如创建广告位媒体应用渠道id
     */
    private String gid;
    /**
     * Android:app 包名;
     * ios:bundle id
     */
    private String bundle;
    /**
     * 手机应用商店版本 冗余旧字段，请使用device 对象下的字
     * 段
     */
    private String appstoreversion;
    /**
     * back url 返回 scheme
     */
    private String appscheme;
    /**
     * 媒体信息
     */
    private String publisher;
}
