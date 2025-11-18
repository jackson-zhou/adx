package com.dezhong.adx.rtb.manager.yuanjie.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/2 15:40.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YuanJieAppReq {
    /**
     * 应⽤名
     */
    private String name;
    /**
     * 应⽤包名，对于 Android 是应⽤的 PackageName，对于 iOS
     * 是 BundleIdentifier
     */
    private String pkg;
    /**
     * 应⽤版本号
     */
    private String version;
}
