package com.dezhong.adx.rtb.manager.yixin.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/4/20 18:52
 */
@Data
public class YiXinDataObjectRes {
    /**
     * ⼴告位ID
     */
    private Long adid;
    /**
     * ⼴告体列表
     */
    private List<YiXinAdResponseAdRes> ads;
}
