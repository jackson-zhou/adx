package com.dezhong.adx.rtb.manager.yuanjie.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/2 14:52.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YuanJieAdSlotReq {
    /**
     * 应⽤id，联系平台获取
     */
    private String appid;
    /**
     * ⼴告位id，联系平台获取
     */
    private String adid;
    /**
     * ⼴告类型
     * 1:开屏⼴告， 2:信息流⼴告， 3:banner⼴告 ，4：插屏
     * ⼴告
     */
    private Integer ad_type;
}
