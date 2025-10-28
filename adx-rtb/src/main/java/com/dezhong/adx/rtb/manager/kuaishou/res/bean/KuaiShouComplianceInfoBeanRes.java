package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

/**
 * @author by cjf on 2022/07/07.
 */
@Data
public class KuaiShouComplianceInfoBeanRes {

    /** 物料区跳转行为
     * 0：直接进行下载，默认值
     * 1：跳转一期合规弹窗
     * 2：跳转中间自拼落地页
     * 3：点击无响应
     * */
    private Integer materialJumpType;
    /** actionBar 跳转行为
     * 0：直接进行下载，默认值
     * 1：跳转一期合规弹窗
     * 2：跳转中间自拼落地页
     * 3：点击无响应
     * */
    private Integer actionBarType;
    /** 非actionBar 跳转行为
     * 0：直接进行下载，默认值
     * 1：跳转一期合规弹窗
     * 2：跳转中间自拼落地页
     * 3：点击无响应
     * */
    private Integer describeBarType;
    /** 合规文本展示开关，0-关闭，1-开启 */
    private Integer titleBarTextSwitch;
}
