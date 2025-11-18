package com.dezhong.adx.rtb.manager.kuaishou.res;

import com.dezhong.adx.rtb.manager.kuaishou.res.bean.KuaiShouImpAdInfoBeanRes;
import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/5/23 11:30
 */
@Data
public class KuaiShouRes {
    /**
     * 响应状态码，1 代表成功， 其它代表错误
     */
    private Long result;
    /**
     * 请求 ID
     */
    private Long llsid;
    /**
     * 错误信息
     */
    private String errorMsg;
    /**
     * 下发广告信息
     */
    private List<KuaiShouImpAdInfoBeanRes> impAdInfo;
}
