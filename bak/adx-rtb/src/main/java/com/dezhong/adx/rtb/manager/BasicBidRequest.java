package com.dezhong.adx.rtb.manager;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.protobuf.GeneratedMessageV3;
import lombok.Data;

/**
 * @author by cjf on 2021/04/25.
 */
@Data
public class BasicBidRequest {

    @JSONField(serialize = false)
    private String impid;
    @JSONField(serialize = false)
    private Integer tagid;
    @JSONField(serialize = false)
    private String url;
    /** 底价,分 */
    @JSONField(serialize = false)
    private int bidfloor;
    /** 利润,分 */
    @JSONField(serialize = false)
    private int rofit;
    @JSONField(serialize = false)
    public GeneratedMessageV3.Builder<?> pdFormat;

}
