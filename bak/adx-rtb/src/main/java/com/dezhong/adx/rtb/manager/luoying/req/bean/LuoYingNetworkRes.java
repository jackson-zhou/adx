package com.dezhong.adx.rtb.manager.luoying.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/3/11 15:41.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LuoYingNetworkRes {
    /**
     * 网络类型
     * 1:2g
     * 2:3g
     * 3:wifi
     * 4:unknown
     * 5:4G
     * 6:5G
     */
    private Integer connect_type;
    /**
     * 移动设备ip
     */
    private String ip;
}
