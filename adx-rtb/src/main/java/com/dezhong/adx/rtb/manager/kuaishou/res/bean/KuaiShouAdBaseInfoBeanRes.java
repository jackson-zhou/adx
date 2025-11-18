package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

/**
 * @author Szl
 * @date 2022/5/23 19:13
 */
@Data
public class KuaiShouAdBaseInfoBeanRes {
    /**
     * 广告创意 id
     */
    private Long creativeId;
    /**
     * 广告主 id
     */
    private Long accountId;
    /**
     * 广告来源标识 1 代表直投 2
     * 代表其它(主要为 adx)
     */
    private Integer adSourceType;
    /**
     * 广告自身广告语
     */
    private String adDescription;
    /**
     * 广告来源描述信息(比如
     * adx 来自 xxx 的广告)
     */
    private String adSourceDescription;
    /**
     * 广告标识 icon
     */
    private String adMarkIcon;
    /**
     * 广告操作类型 1：app 下载2：H5
     */
    private Integer adOperationType;
    /**
     * 广告 action 文本描述，如点击下载 查看详情等
     */
    private String adActionDescription;
    /**
     * app 名称 针对app 下载类广告
     */
    private String appName;
    /**
     * app 的应用 icon
     */
    private String appIconUrl;
    /**
     * app 包名 针对app 下载类广告
     */
    private String appPackageName;
    /** app 上传更新时间，单位为毫秒 */
    private Long appUpdateTime;
    /**
     * app 应用评分(eg:0,5,10,15...50)
     */
    private Integer appScore;
    /**
     * 千次展现预估收益，仅headbiding 场景显示该字段。单位：分
     */
    private Integer ecpm;
    /**
     * 产品名称
     */
    private String productName;
    /**
     * 展现上报 url，上报条件：
     * 1. 非视频广告:50%以上像素点在用户屏幕上并且持续可见时间超过 1 秒钟。2. 视频广告:50%以上像素点在用户屏幕上并且视频
     * 开始播放。
     * 3. 客户端需要进行宏替换，
     * 将 PR 宏替换为二价计费后的计费价格（单位： 分/千次展现）, 需要价格加密将 PRTYPE 宏替换为encrypt, 加密算法见后
     */
    private String showUrl;
    /**
     * 点击上报 url，客户端需要进行宏替换：
     * 将“ WIDTH ”替换为实际广告位的宽，单位为像素；
     * 将“ HEIGHT ”替换为实际广告位的高，单位为像素；
     * 将“   DOWN_X   ”替换为用户手指按下时的横坐标； 将“   DOWN_Y   ”替换为用户手指按下时的纵坐标； 将“ UP_X   ”替换为用户手指离开屏幕时的横坐标； 将“ UP_Y   ”替换为用户手指离开屏幕时的纵坐标；
     */
    private String clickUrl;
    /**
     * 转化链路上报 url，客户端
     * 需要进行宏替换：
     * 将 ACTION	宏替换为具体的行为，具体定义如下：
     * 30: 开始下载
     * 31: 下载完成
     * 32: 安装完成
     * 33: 下载暂停
     * 34: 下载继续
     * 35：下载删除
     * <p>
     * 399: 开始播放
     * 21：播放 3s（第一遍）
     * 22：播放 5s（第一遍）
     * 400: 播放完成
     * 600 : winnotice(仅 RTB 场景)
     * <p>
     * 3：广告关闭
     * 4 : 减少此类广告
     * <p>
     * <p>
     * 将 PR 宏替换为二价计费后的计费价格（单位： 分/千次展现）, 需要价格加密将 PRTYPE 宏替换为encrypt, 加密算法见后
     */
    private String convUrl;
    /**
     * app 版本
     */
    private String appVersion;
    /**
     * 开发者名称
     */
    private String corporationName;
    /**
     * 下载包大小，单位 byte，
     */
    private Long packageSize;
}
