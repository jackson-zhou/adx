package com.dezhong.adx.rtb.manager.guangdiantong.res;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/5/30 12:32
 */
@Data
public class GuangDianTongRes {
    /**
     * 广告ID
     */
    private String ad_id;
    /**
     * 曝光上报链接
     */
    private String impression_link;
    /**
     * 视频播放信息上报链接
     */
    private String video_view_link;
    /**
     * 点击上报链接
     */
    private String click_link;
    /**
     * 当广告被点击后，发生的交互行为类型。对不同交互类型的广告，处理方式有差异：
     * 1. 可以根据该参数值进行不同方式的渲染
     * 2. 该参数取值不同，点击上报返回数据的处理方式不同，详见点击上报响应数据部分
     * 3.对app下载类型的广告还需要进行转化上报，详见转化上报部分
     */
    private Integer interact_type;
    /**
     * 转化上报地址（需要宏替换，详见转化上报请求数据部分）
     */
    private String conversion_link;
    /**
     * 素材类型。目前共有图片、图文和视频等3种类型。不同类型广告位支持的素材类型有差别，同一素材类型在不同类型广告位上的物料也有差别，具体情况是：
     *
     * 1. 开屏广告有图片和图文两种，物料如下：
     * a. 2图片: 一张宽高比为640:960或640:1136的图片（img_url字段，640:1136图片仅支持ios系统，图片宽高比由请求字段pos.weight和pos.height决定）
     * b. 7图文: 一张宽高比为640:960或640:1136的图片(img_url字段，640:1136图片仅支持ios系统，图片宽高比由请求字段pos.weight和pos.height决定)，两段文字(title, description)
     * c. 11 图文：一张宽高比为1080:1920的图片(img_url字段，图片宽高比由请求字段pos.weight和pos.height决定)，一张icon小图(img2_url，开屏广告无需使用)，两段文字(title, description)
     *
     * 2. 原生广告有图文和视频两种，物料如下:
     * a. 7 图文：三张小图（img_list，创建广告位时选择多主图，宽高比均为228:150的三张图片），两段文字(title, description)
     * b. 11图文: 一张大图（img_url，创建广告位时选择尺寸)，一张icon小图(img2_url)，两段文字(title, description)
     * c. 20 横视频：一张大图（img_url，创建广告位时选择尺寸)，一张icon小图(img2_url)，两段文字(title, description) ，一条宽高比为1280:720的视频(video_url)
     * d. 20 竖视频：一张大图（img_url，创建广告位时选择尺寸)，一张icon小图(img2_url)，两段文字(title, description) ，一条宽高比为720:1280的视频(video_url)
     * e. 24图文：三张小图（img_list，创建广告位时选择多主图，宽高比均为228:150的三张图片），两段文字(title, description)
     *
     * 3. 激励视频广告位依据app横竖状态返回横版视频或者竖版视频；注意：当创建激励视频广告位时选择竖屏状态下能出横版视频时，请保证视频播放器能兼容处理横竖版视频的展现；物料如下：
     * a. 20横视频：一张1280:720的大图（img_url)，一张300：300的小图(img2_url)，两段文字(title, description) ，>一条宽高比为16:9的视频(video_url)
     * b. 20竖视频：一张720:1280的大图（img_url)，一张300：300的小图(img2_url)，两段文字(title, description) ，一条宽高比为9:16的视频(video_url)广告渲染样式可参考见附录广告渲染样式示例。
     */
    private Integer crt_type;
    /**
     * 广告的图片url
     */
    private String img_url;
    /**
     * icon url
     */
    private String img2_url;
    /**
     * 三图两文广告的三张小图url
     */
    private List<String> img_list;
    /**
     * 广告图片宽
     */
    private Integer img_width;
    /**
     * 广告图片高
     */
    private Integer img_height;
    /**
     * 广告标题
     */
    private String title;
    /**
     * 广告描述
     */
    private String description;
    /**
     * 视频url
     */
    private String video_url;
    /**
     * 视频宽度，单位像素
     */
    private Integer video_width;
    /**
     * 视频高度，单位像素
     */
    private Integer video_height;
    /**
     * 安卓APP包名
     */
    private String package_name;
    /**
     * ios应用id
     */
    private Long app_id;
    /**
     * 视频时长
     */
    private Integer video_duration;
    /**
     * 视频文件大小，单位为KB
     */
    private Integer video_file_size;
    /**
     * 广告的应用安装定向类型
     */
    private String relation_target;
    /**
     * 应用直达url
     */
    private String customized_invoke_url;
    private String universal_link;
    /**
     * 厂商应用商店下载页url
     */
    private String market_url;
    /**
     * 应用下载url
     */
    private String package_url;
    /**
     * 落地页url
     */
    private String landing_page_url;
    /**
     * 安卓应用信息url
     */
    private String app_info_url;
    /**
     * 安卓应用名称
     */
    private String app_name;
    /**
     * 安卓应用开发者名称
     */
    private String advertiser_name;
    /**
     * 安卓应用版本
     */
    private String app_version;
    /**
     * 表示本条广告实时的eCMP价格层级标签，每个层级标签对应线下约定的eCPM价格范围，成功返回值为String类型数字或字母，类型为String，具体含义线下约定对齐
     */
    private String ecpm_level;
    /**
     * 单位“分”
     * 获取本次请求优量汇的参竞价格
     */
    private Integer ecpm;
    /**
     * 单位“分”
     * 仅针对RTB接入方式的实时竞价流量适用
     */
    private Integer rtb_price;
    /**
     * 竞胜上报链接(需要宏替换，详见竞胜上报请求数据部分)
     */
    private String win_notice_url;
    /**
     * 竞败上报链接(需要宏替换，详见竞败上报请求数据部分)
     */
    private String loss_notice_url;
    /**
     * 小程序原始id，详见附录微信小程序/小游戏广告处理逻辑
     */
    private String wechat_app_username;
    /**
     * 拉起小程序页面，详见附录微信小程序/小游戏广告处理逻辑
     */
    private String wechat_app_path;

    public static void main(String[] args) {

        JSONObject jsonObject = JSON.parseObject("{\"ret\":0,\"msg\":\"\",\"data\":{\"8050018672826551\":{\"list\":[{\"impression_link\":\"http://v.gdt.qq.com/gdt_stats.fcg?viewid=bSVdor67lmXY5!eoxbZOOOOb_CQu1rpTvJWGM8AVi0E3iy!2VnzgHLzz_dIL6pq5Fi8LxPtJYIBFM2jYvVXbDGMGQrr63raQ_9tzhiFUUlAjs1Bg_LUzJYNcxaOA!5MG!MwjlLYc!2CUmeGx6oWfp!BidFhL1ZzybbRTGcbUT1LynM1imRxQGexJkjBDHquCv7szfLd_ThR0S1cAqtlAIQ&i=1&os=2&datatype=json\",\"click_link\":\"http://c.gdt.qq.com/gdt_mclick.fcg?viewid=bSVdor67lmXY5!eoxbZOOOOb_CQu1rpTvJWGM8AVi0E3iy!2VnzgHLzz_dIL6pq5Fi8LxPtJYIBFM2jYvVXbDGMGQrr63raQ_9tzhiFUUlAjs1Bg_LUzJYNcxaOA!5MG!MwjlLYc!2CUmeGx6oWfp!BidFhL1ZzybbRTGcbUT1LynM1imRxQGexJkjBDHquCv7szfLd_ThR0S1cAqtlAIQ&jtype=0&i=1&os=2&asi=%7B%22mf%22%3A%22Xiaomi%22%7D&acttype=0&s=%7B%22req_width%22%3A%22__REQ_WIDTH__%22%2C%22req_height%22%3A%22__REQ_HEIGHT__%22%2C%22width%22%3A%22__WIDTH__%22%2C%22height%22%3A%22__HEIGHT__%22%2C%22down_x%22%3A%22__DOWN_X__%22%2C%22down_y%22%3A%22__DOWN_Y__%22%2C%22up_x%22%3A%22__UP_X__%22%2C%22up_y%22%3A%22__UP_Y__%22%7D\",\"interact_type\":0,\"crt_type\":11,\"title\":\"链家717，租房换新季！\",\"description\":\"两室一厅两卫+大阳台，家用电器齐全，佣金每1000减200！\",\"img_url\":\"http://pgdt.gtimg.cn/gdt/0/DAAPzYQAUAALQABZBZXLOKDKDSAgqS.jpg/0?ck=bb5fd85d2dfe45d89c73d52f6391905a\",\"img2_url\":\"http://pgdt.gtimg.cn/gdt/0/DAAPzYQAEsAEsAAUBZXK6GCzdJLQFu.jpg/0?ck=9807f69989ad965535fae4448e63dbd0\"},{\"impression_link\":\"http://v.gdt.qq.com/gdt_stats.fcg?viewid=!mq3jem6jprY5!eoxbZOODQykDLHprRMH65OvFKKvnuxmHadHDFZmHxCVhJgx4qdXJfEF3BzMO7ycM5WNA6vqTBcYqdnce!KjHDlc7j9XMPkPH7zXU5N9rEmO6tBdDvcoy5h9Q6V6NoZu3G8BRBT1vxgY5E3IlquQhNO0DqSWuOgpnXINM0Gbap7qjZMAzQ2LWZpHEZeu_Ix0wRx3Df14w&i=1&os=2&datatype=json\",\"click_link\":\"http://c.gdt.qq.com/gdt_mclick.fcg?viewid=!mq3jem6jprY5!eoxbZOODQykDLHprRMH65OvFKKvnuxmHadHDFZmHxCVhJgx4qdXJfEF3BzMO7ycM5WNA6vqTBcYqdnce!KjHDlc7j9XMPkPH7zXU5N9rEmO6tBdDvcoy5h9Q6V6NoZu3G8BRBT1vxgY5E3IlquQhNO0DqSWuOgpnXINM0Gbap7qjZMAzQ2LWZpHEZeu_Ix0wRx3Df14w&jtype=0&i=1&os=2&asi=%7B%22mf%22%3A%22Xiaomi%22%7D&acttype=1&s=%7B%22req_width%22%3A%22__REQ_WIDTH__%22%2C%22req_height%22%3A%22__REQ_HEIGHT__%22%2C%22width%22%3A%22__WIDTH__%22%2C%22height%22%3A%22__HEIGHT__%22%2C%22down_x%22%3A%22__DOWN_X__%22%2C%22down_y%22%3A%22__DOWN_Y__%22%2C%22up_x%22%3A%22__UP_X__%22%2C%22up_y%22%3A%22__UP_Y__%22%7D\",\"conversion_link\":\"http://t.gdt.qq.com/conv/alliance/api/conv?client=6&action_id=__ACTION_ID__&click_id=__CLICK_ID__&product_id=1106228530\",\"interact_type\":1,\"crt_type\":11,\"title\":\"沙城传说\",\"description\":\"经典传奇回归，开局一把木剑，打蜈蚣爆出屠龙刀，系统回收，过瘾\",\"img_url\":\"http://pgdt.gtimg.cn/gdt/0/DAAEEh2AUAALQABQBZXZivCx-g1rXm.jpg/0?ck=5422e0280124288729a93a024896e7c5\",\"img2_url\":\"http://pgdt.gtimg.cn/gdt/0/DAAEEh2AEsAEsAAXBZXZiXDY-kMKbV.jpg/0?ck=c6066c8bae5de0fad07ab0739852ea5f\"}]}}}");
        String listData = jsonObject.getJSONObject("data").getJSONObject("8050018672826551").getJSONArray("list").toJSONString();
        System.out.println(listData);
        List<GuangDianTongRes> lists = JSON.parseArray(listData, GuangDianTongRes.class);
        System.out.println(JSON.toJSONString(lists));
    }
}
