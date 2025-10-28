package com.dezhong.adx.rtb.manager.meiyue.res;

import com.dezhong.adx.rtb.manager.meiyue.res.bean.MeiYueSeatBidRes;
import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/3/24 10:59.
 */
@Data
public class MeiYueRes {
    /**
     * 请求 ID，与应该 id 对应
     */
    private String id;
    /**
     * 错误码，0 表示成功
     */
    private Integer code;
    /**
     * 错误信息
     */
    private String msg;
    /**
     * 广告信息数组
     */
    private List<MeiYueSeatBidRes> seatbid;
}
