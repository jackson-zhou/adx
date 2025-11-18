package com.dezhong.adx.rtb.manager.zyyd.res;

import com.dezhong.adx.rtb.manager.zyyd.res.bean.ZyydDataRes;
import lombok.Data;

/**
 * @author by cjf on 2021/06/18.
 */
@Data
public class ZyydRes {

    /** 0：成功 非0：失败 */
    private Integer code;
    /** 响应id，定位唯一的响应 */
    private String resp_id;
    /** 数据 */
    private ZyydDataRes data;
}
