package com.dezhong.adx.rtb.manager.yongqi.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/3/5 11:58.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YongQiExtReq {
    /**
     * HMS Core 版本号,华为设备必填,详见附录
     */
    private String verCodeOfHms;
    /**
     * 应⽤市场版本号,华为设备必填, 详见附录
     */
    private String verCodeOfAG;
    /**
     * 应⽤市场 App 中设置⾥⾯的国家和地区, 华为设备推荐填写,若获取不到就不填
     */
    private String agCountryCode;
}
