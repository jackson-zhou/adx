package com.dezhong.adx.rtb.manager.meitu.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/1/9 10:49.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeiTuAuthReq {
    /**
     * 媒体 id，管理后台获取
     */
    private String id;
    /**
     * 请求 UNIX 时间戳，精确到秒
     */
    private Integer timestamp;
    /**
     * 参考附录Token 生成说明，有效 5 分钟
     */
    private String token;
}
