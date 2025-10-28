package com.dezhong.adx.rtb.manager.wangxiang.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/12/28 14:14.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WangXiangVideoExtReq {
    /**
     * 1=视频，2=激励视频
     */
    private Integer type;
}
