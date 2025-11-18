package com.dezhong.adx.rtb.manager.zhongmeng.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/11/27 16:51.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ZhongMengReqInfoReq {
    /**
     * 应用分配的token(需众盟运营同学分配)
     */
    private String accessToken;
    /**
     * 分配的广告位ID(需众盟同学分配)
     */
    private String adSlotId;

}
