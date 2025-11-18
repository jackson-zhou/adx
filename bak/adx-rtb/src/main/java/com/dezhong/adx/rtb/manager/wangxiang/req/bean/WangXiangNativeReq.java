package com.dezhong.adx.rtb.manager.wangxiang.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/12/28 15:22.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WangXiangNativeReq {
    /**
     * 扩展字段
     */
    private WangXiangNativeExtReq ext;
}
