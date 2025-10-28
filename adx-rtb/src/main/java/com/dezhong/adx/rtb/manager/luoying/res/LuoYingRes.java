package com.dezhong.adx.rtb.manager.luoying.res;

import com.dezhong.adx.rtb.manager.luoying.res.bean.LuoYingAdsRes;
import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2024/3/11 15:39.
 */
@Data
public class LuoYingRes {
    /**
     * 返回状态,0正常下发
     */
    private Integer code;
    /**
     * 错误描述
     */
    private String msg;
    /**
     * 返回的广告集合
     */
    private List<LuoYingAdsRes> ads;
}
