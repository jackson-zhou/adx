package com.dezhong.adx.rtb.manager.liuyi.res;

import com.dezhong.adx.rtb.manager.liuyi.res.bean.LiuYiAdInfoRes;
import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/3/29 15:46.
 */
@Data
public class LiuYiRes {
    /**
     * 每次请求返回响应的requestId
     */
    private String requestId;
    /**
     * 请求响应出错时的错误码，用于问题排查
     */
    private Integer code;
    /**
     * 请求响应出错时的错误描述，用于问题排查
     */
    private String msg;
    /**
     * 应答广告清单，在无错误码的应答中，会若干个广告描述信息，需要逐个解析，具体最多返回广告个数与请求使用的广告位设置有关
     */
    private List<LiuYiAdInfoRes> data;
}
