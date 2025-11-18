package com.dezhong.adx.rtb.manager.zhongmeng.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/11/27 15:21.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ZhongMengExtDataReq {
    /**
     * 设备制造商，可调用系统接口： android.os.Build.MANUFACTURER 直接获得
     * IOS设备：无需填写
     */
    private String manufacturer;
}
