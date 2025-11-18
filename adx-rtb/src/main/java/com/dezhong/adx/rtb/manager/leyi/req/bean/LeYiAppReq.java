package com.dezhong.adx.rtb.manager.leyi.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <p>
 *
 * @version v.1.0.0
 * @author: Szl
 * @date: 2023/02/13 10:56
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeYiAppReq {
    /**
     * 必填，发起当前请求的应⽤
     * ID （乐奕提供）
     */
    private String id;
    /**
     * 选填，当前应⽤的名称
     */
    private String name;
    /**
     * 选填，当前应⽤的版本信息
     */
    private String ver;
    /**
     * 选填，当前应⽤的包名
     */
    private String bundle;
}
