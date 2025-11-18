package com.dezhong.adx.rtb.manager.zyyd.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/06/18.
 */
@Data
public class ZyydDeeplinkRes {

    /** deeplink相关事件类型，⻅附录deeplink事件
     * 101	deeplink 检测到已安装
     * 102	deeplink 检测未安装（未安装调起失败）
     * 103	deeplink 安装调起成功
     * 104	deeplink 安装调起失败
     * */
    private Integer event;
    /** deeplink相关事件的监控地址 */
    private List<String> imp;

}



