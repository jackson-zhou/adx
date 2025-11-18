package com.dezhong.adx.rtb.manager.meitu.res.bean;

import lombok.Builder;
import lombok.Data;

/**
 * @author by szl on 2023/1/9 12:05.
 */
@Data
public class MeiTuAppPermissionRes {
    /**
     * 0 代表隐私权限，1 代表常规权限
     */
    private Integer permission_type;
    /**
     * 描述
     */
    private String describe;
    /**
     * 说明
     */
    private String title;
}
