package com.dezhong.adx.rtb.manager.paijin.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/13 16:33.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaiJinExtReq {
    /**
     * 是否支持宏替换	1-是，0-否
     */
    private Integer supportDeeplink;
}
