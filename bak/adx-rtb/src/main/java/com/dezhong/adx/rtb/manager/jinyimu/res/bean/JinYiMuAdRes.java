package com.dezhong.adx.rtb.manager.jinyimu.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl Create on 2022/08/28 12:25
 */
@Data
public class JinYiMuAdRes {
    /**
     * 出价,单位:千次分，固价或RTB竞价时使用
     */
    private Integer price;
    /**
     * creativeId(素材编号)
     */
    private String crid;
    /**
     * 广告素材信息
     */
    private JinYiMuAdmRes adm;
    /**
     * 数组,广告主主域名或顶级域名
     */
    private List<String> adomain;
    /**
     * 应用名称，下载类广告使用
     */
    private String appname;
    /**
     * App包名，下载类广告使用
     */
    private String bundle;
    /**
     * 应用其他信息
     */
    private JinYiMuAppInfoRes appinfo;
    /**
     * CampaignID(活动编号)
     */
    private String cid;
    /**
     * 点击类型：
     * <p>
     * 1：app内浏览器打开
     * <p>
     * 2：外跳，系统默认浏览器打开
     * <p>
     * 3：app内下载，会询问是否下载
     * <p>
     * 4：app内直接下载，不作提示
     * <p>
     * 5：deeplink
     * <p>
     * 6: 二次访问下载
     * <p>
     * 7: 小程序吊起
     * <p>
     * <p>
     * 说明：返回下载形式(3、4、6)同时，deeplink可能不为空，需要优先吊起deeplink。
     * <p>
     * <p>
     * 优先级：如果返回deeplink(成功、失败事件上报)优先吊起
     * deeplink -> 小程序吊起 -> 下载应用（下载事件上报) -> 落地页
     */
    private Integer action;
    /**
     * 广告位类型参考X.2 Slot Type
     */
    private Integer slottype;
    /** 全屏类型
     0：全屏
     1：局部*/
    private Integer clickmodel;
    /**
     *摇一摇类型
     * 0：不启用
     * 1：启动
     */
    private Integer shakemodel;

    /**
     * 广告平台小图标地址:显示平台的广告logo
     */
    private String adlogo;
    /**
     * 广告平台文字地址:一般包含文字:'广告'，媒体也可以自渲染
     */
    private String adtext;
}
