package com.dezhong.adx.rtb.bean.bid;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/09/26 10:31
 * BidResponse的拓展类
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BidResponseExt {
    /** 预算编号 */
    private Integer dspId;
    /** 应用编号 */
    private String appBundle;
    /** 请求关键字 */
    private String queryWord;
}
