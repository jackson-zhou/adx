package com.dezhong.adx.rtb.manager.hongtudongli.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2022/11/22 17:40.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HongTuDongLiAssetTitleReq {
    /**
     * title最大支持长度
     */
    private Integer len;
}
