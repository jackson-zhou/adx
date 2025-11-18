package com.dezhong.adx.rtb.controller.fanwei.res.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/7 12:07.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FanWeiAppDescRes {
    /**
     * app名称
     */
    private String name;
    /**
     * app包名
     */
    @JSONField(name = "packagex")
    private String packagex;
    /**
     * app icon图
     */
    private String app_icon;
    /**
     * ios app store id
     */
    private String app_id;
    /**
     * 唤起目标小程序的移动应用ID, 可不填, 具体微信SDK文档描述(opens new window)
     */
    private String wx_binded_app;
    /**
     * 唤起的微信小程序id
     */
    private String wx_program_id;
    /**
     * 微信小程序唤起后打开的页面路径,默认是小程序主页
     */
    private String wx_target_path;
}
