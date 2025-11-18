package com.dezhong.adx.rtb.manager.puxing.res;

import com.dezhong.adx.rtb.manager.puxing.res.bean.PuXingAdInfosRes;
import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/3/27 18:58.
 */
@Data
public class PuXingRes {
    /**
     * ⼴告信息，AdInfo
     */
    private List<PuXingAdInfosRes> adInfos;
    /**
     * 错误原因
     */
    private String msg;
    /**
     * 对应请求参数的唯⼀ID
     */
    private String reqId;
    /**
     * 状态码，200:正常响应
     */
    private Integer status;
}
