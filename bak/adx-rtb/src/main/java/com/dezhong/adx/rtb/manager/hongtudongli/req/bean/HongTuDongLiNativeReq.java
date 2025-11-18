package com.dezhong.adx.rtb.manager.hongtudongli.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2022/11/22 17:45.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HongTuDongLiNativeReq {
    /**
     * native广告所需物料资产信息
     */
    private List<HongTuDongLiAssetReq> assets;
    /**
     * 物料类型说明：
     *
     * 501：Native splash（也就是开屏和插屏广告）；
     * 502：Banner（横幅广告）；必填： img主图； 3：Native（信息流广告）；
     */
    private Integer layout;
}
