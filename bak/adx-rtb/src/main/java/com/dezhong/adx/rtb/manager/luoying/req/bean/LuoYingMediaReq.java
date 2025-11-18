package com.dezhong.adx.rtb.manager.luoying.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/3/11 15:58.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LuoYingMediaReq {
    /**
     * 合作方id,联系商务，平台提供
     */
    private String m_id;
    /**
     * 广告id, 联系商务，平台提供
     */
    private String adid;
    /**
     * 1:横幅 2：插屏 3：开屏 6: 视频 7：信息流
     */
    private Integer adt;
    /**
     * 广告位宽
     */
    private Integer width;
    /**
     * 广告位高
     */
    private Integer height;
}
