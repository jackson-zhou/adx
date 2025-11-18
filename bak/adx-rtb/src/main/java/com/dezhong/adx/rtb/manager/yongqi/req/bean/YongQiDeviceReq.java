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
public class YongQiDeviceReq {
    /**
     * 阿⾥设备标识
     */
    private String aaid;
    /**
     * 设备相关标识, 相关问题请咨询运营，获取⽅法参考：设备相关标识
     */
    private String boot_mark;
    /**
     * 同上
     */
    private String update_mark;
    /**
     * 部分预算要求提供, 相关问题请咨询运营
     */
    private String paid;
    /**
     * 部分预算要求提供
     */
    private String caid;
    /**
     * 部分预算要求提供
     */
    private String caidVersion;
}
