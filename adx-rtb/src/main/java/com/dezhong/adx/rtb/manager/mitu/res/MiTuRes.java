package com.dezhong.adx.rtb.manager.mitu.res;

import com.dezhong.adx.rtb.manager.mitu.res.bean.MiTuAdRes;
import lombok.Data;

@Data
public class MiTuRes {
    /**
     * 响应状态码，0 表示 OK
     */
    private Integer code;
    /**
     * 响应消息
     */
    private String msg;
    /**
     * 广告信息
     */
    private MiTuAdRes data;
    /**
     * 请求唯一标识符
     */
    private String unique;
}
