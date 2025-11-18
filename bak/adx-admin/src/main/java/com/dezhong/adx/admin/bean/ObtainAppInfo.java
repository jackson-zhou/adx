package com.dezhong.adx.admin.bean;

import lombok.Data;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 爬取应用信息
 *
 * @author by cjf on 2019/03/15.
 */
@Data
public class ObtainAppInfo {
    // 包名
    private String appBundle;
    // 应用名称
    private String appName;
    // 下载数文字
    private String downloadStr;
    // 下载数
    private long downloadNum;
    // 开发者名称
    private String devName;
    // 描述
    private String desc;
    // 权限
    private String permissions;
    // 权限url
    private String permissionsUrl;
    // 隐私政策
    private String privacyPolicyUrl;
    // 截图
    private List<String> screenshots;
    // 图标
    private String icon;
    // 更新说明
    private String changeLog;
    // 版本名称
    private String version;


    public void setVersion(String version) {
        if (StringUtils.hasText(version)) {
            version = version.trim().replace("V", "").replace("v", "");
        }
        this.version = version;
    }
}
