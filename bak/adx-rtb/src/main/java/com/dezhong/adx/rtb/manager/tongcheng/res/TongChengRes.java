package com.dezhong.adx.rtb.manager.tongcheng.res;

import com.dezhong.adx.rtb.manager.tongcheng.res.bean.TongChengDataRes;
import lombok.Data;

/**
 * @author by szl on 2023/2/6 19:36.
 */
@Data
public class TongChengRes {
    /**
     * 响应状态码
     */
    private String code;
    /**
     * 请求唯一ID
     */
    private String uuid;
    /**
     * 响应状态标记
     */
    private String message;
    /**
     * 广告填充数据
     */
    private TongChengDataRes data;
}
