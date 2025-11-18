package com.dezhong.adx.rtb.manager.zyyd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2021/06/18.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ZyydAppReq {
    /** app name */
    private String name;
    /** app 版本 */
    private String version;
    /** app 包名。对于 Android,是应用的 packageName;对于 iOS,是 Bundle identifier */
    private String package_name;
}
