package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/10/07 14:45
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanBannerReq {
    /**
     * 广告位宽度
     */
    private Integer w;
    /**
     * 广告位高度,保持原始渲染位置的高宽比
     */
    private Integer h;
    /**
     * 广告位在屏幕位置， 参见（ 6.5 Ad Position） http://www.iab.net/media/file/OpenRTBAPi
     * SpecificationVersion2_2.pdf
     */
    private Integer pos;
}
