package com.dezhong.adx.rtb.manager.baixun.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.baixun.req.bean.*;
import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaiXunReq extends BasicBidRequest {
    /**
     * 竞价请求唯一 ID
     */
    private String id;
    /**
     * 竞价广告位，数组，有且只有一个成员
     */
    private List<BaiXunImpReq> imp;
    /**
     * 网站信息
     */
    private BaiXunSiteReq site;
    /**
     * App 信息
     */
    private BaiXunAppReq app;
    /**
     * 设备信息
     */
    private BaiXunDeviceReq device;
    /**
     * 用户信息
     */
    private BaiXunUserReq user;
    /**
     * 行业代码（参考附录：行业分类）
     */
    private String cat;
    /**
     * 屏蔽的行业，多个以逗号分隔
     */
    private String bcat;
    /**
     * 屏蔽的域名，多个以逗号分隔
     */
    private String badv;
    /**
     * https 环境 0-不限 1-只支持 https
     */
    private Integer https;
    /**
     * 0-未知 1-支持deeplink	2-不支持
     */
    private Integer deeplink;
    /**
     * 扩展信息
     */
    private String ext;
    /**
     * 0-不支持 1-支持
     */
    private Integer download;
}
