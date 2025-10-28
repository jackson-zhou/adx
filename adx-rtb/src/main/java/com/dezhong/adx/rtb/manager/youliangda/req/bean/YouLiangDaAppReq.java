package com.dezhong.adx.rtb.manager.youliangda.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouLiangDaAppReq {
    /**
     * AppId，请联系商务提供
     */
    private String appId;
    /**
     * APP名称。如，墨迹天⽓
     */
    private String appName;
    /**
     * AppId，请联系商务提供
     * APP名称。如，墨迹天⽓
     */
    private String packageName;
    /**
     * APP版本名。如，1.0.1
     */
    private String versionName;
    /**
     * APP版本号。如，101
     */
    private Integer versionCode;
    /**
     * 设备App应⽤包名列表
     */
    private List<String> pkgList;
}
