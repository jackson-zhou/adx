package com.dezhong.adx.rtb.manager.yunda.res;

import com.dezhong.adx.rtb.manager.yunda.res.bean.YunDaAdRes;
import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/5/8 11:47.
 */
@Data
public class YunDaRes {
    /**
     * 请求id,回填请求的id
     */
    private String req_id;
    /**
     * 响应状态码。0=正常。-1=无填充
     */
    private Integer code;
    /**
     * 广告结果信息
     */
    private List<YunDaAdRes> ads;
    /**
     * 广告价格,单位分,固价广告无此字段填充
     */
    private Double price;
}
