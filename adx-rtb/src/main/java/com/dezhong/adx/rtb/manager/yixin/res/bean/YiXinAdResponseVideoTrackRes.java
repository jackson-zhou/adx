package com.dezhong.adx.rtb.manager.yixin.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/4/20 18:35
 */
@Data
public class YiXinAdResponseVideoTrackRes {
    /**
     * 类型 1：开始；2：完成；3：暂停；4：关闭；5：继续； 6：观看；7：点击; 8:
     */
    private Integer type;
    /**
     * ⽆法播放
     */
    private Integer t;
    /**
     * 视频播放t秒后，发 送对应监测
     */
    private List<String> url;
}
