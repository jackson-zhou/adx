package com.dezhong.adx.rtb.manager.woke.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/31
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class AppInfoResBean {
    /*  APP 权限说明地址*/
    private String app_permission_url;
    /*     APP 版本号*/
    private Integer app_version_code;
    /*  APP 版本名*/
    private String app_version_name;
    /* 截图*/
    private List<Object> app_snapshots;
    /*  APP 作者*/
    private String app_author;
    /*  APP 隐私政策地址*/
    private String app_privacy_url;
}
