package com.dezhong.adx.rtb.bean.bid;

import lombok.Builder;
import lombok.Data;

/**
 * @author by cjf on 2021/07/27.
 */
@Data
public class Deal {

    /** 直接交易的唯一ID */
    private String id;
    /** 千次展示底价 */
    private Integer bidfloor;
    /** 的覆盖竞价请求中的竞拍类型， 1表示第一价格竞拍，2标识第二价格竞拍， 3表示使用bidfloor可以作为交易价格（固定价格） */
    private Integer at;

}
