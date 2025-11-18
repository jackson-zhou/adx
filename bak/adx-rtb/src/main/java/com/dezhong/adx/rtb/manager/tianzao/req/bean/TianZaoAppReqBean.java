package com.dezhong.adx.rtb.manager.tianzao.req.bean;

import lombok.Builder;
import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/9
 */
@Data
@Builder
public class TianZaoAppReqBean {
    /*	Required	广告位 id(联系平台商务人员获取) */
    private String appId;
    /*	Required	app 名称 */
    private String appName;
    /*	Required	app 包名，(iOS 填写 bundleID,安卓填写包名） */
    private String packageName;
    /*	Optional	app类型「我们没有」 */
    private String appCategory;
    /*	Required	app 版本 */
    private String version;
    /*	Optional	纬度 */
    private String latitude;
    /*	Optional	经度 */
    private String longitude;
    /*	Required	应用商店下载地址 */
    private String storeUrl;
}
