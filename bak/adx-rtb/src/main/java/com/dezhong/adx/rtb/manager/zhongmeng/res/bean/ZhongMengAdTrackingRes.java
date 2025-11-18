package com.dezhong.adx.rtb.manager.zhongmeng.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/11/27 16:53.
 */
@Data
public class ZhongMengAdTrackingRes {
    /**
     * 延迟响应检测地址的时间,单位秒
     */
    private Integer delay;
    /**
     * 监测项针对的元数据索引值
     */
    private Integer materialMetaIndex;
    /**
     * 监测类型
     * 0:广告被点击
     * 1:广告被展现
     * 2:广告被关闭
     * 3:广告加载
     * 4:广告被跳过
     * 100:视频开始播放
     * 101:视频全屏
     * 102:视频播放结束
     * 103:点击预览图播放视频
     * 104:视频播放25%
     * 105:视频播放50%
     * 106:视频播放75%
     * 107:视频静音播放
     * 108:视频播放0%
     * 109:视频播放100%
     * 111:视频播放暂停
     * 1000:开始下载推广APP
     * 1001:下载完成推广APP
     * 1002:开始安装推广APP
     * 1003:安装完成推广APP
     * 1004:激活推广APP 10000:deeplink调起成功10001：deeplink调起失败
     * 10003：deeplink点击前回调
     */
    private Integer trackingEventType;
    /**
     * 监测链接（所有链接依次上报）
     */
    private List<String> trackingUrls;
    /**
     * 针对post上报,该字段为请求体,存
     * 在宏字段替换,请注意.
     */
    private String extData;
    /**
     * 上报地址请求方法类型：
     * 【0:get请求；1:post请求】
     * 该值为0或者不存在默认为get请
     * 求
     */
    private Integer methodType;

}
