package com.dezhong.adx.rtb.manager.pdd.res;

import com.dezhong.adx.rtb.manager.pdd.res.bean.PddSeatbidRes;
import lombok.Data;

import java.util.List;

@Data
public class PddRes {
    /**
     * 由拼多多分配给媒体广告平台的唯一 id.
     */
    private String adx_id;
    /**
     * 每次请求的唯一标识
     */
    private String request_id;
    /**
     * 拼多多标识本次请求的请求 id
     */
    private String bid_id;
    /**
     * seatbid 对象列表
     */
    private List<PddSeatbidRes> seatbid;
    /**
     * 不竞价的理由；附录 6.7
     */
    private Integer nbr;
    /**
     * 扩展信息.json 字符串，媒体广告平台和拼多多约定
     */
    private String ext;
}
