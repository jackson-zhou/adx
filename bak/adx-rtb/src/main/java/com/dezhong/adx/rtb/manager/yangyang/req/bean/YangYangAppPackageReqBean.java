package com.dezhong.adx.rtb.manager.yangyang.req.bean;

import lombok.Builder;
import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Data
@Builder
public class YangYangAppPackageReqBean {
    /*	否	app 名称*/
    private String app_name;
    /*	否	app 包名*/
    private String pkg_name;
    /*	否	app 版本号*/
    private String app_version;
    /*	否	是否系统预装 app*/
    private Boolean system_app;
    /*	否	首次安装的时间戳，毫秒级*/
    private Integer first_install_time;
    /*	否	最后升级更新的时间戳，毫秒级*/
    private Integer last_update_time;
}
