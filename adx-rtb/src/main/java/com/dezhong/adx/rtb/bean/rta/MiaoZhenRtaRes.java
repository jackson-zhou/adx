package com.dezhong.adx.rtb.bean.rta;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2022/08/01.
 */
@Data
public class MiaoZhenRtaRes {
    /**
     * ok 身份验证通过
     * bad signature  验证不通过返回 bad signature
     * no such accessKeyId  系统未分配过该 accessKeyId
     * body is empty  body 为空
     * body size not in range [1, BODY_MAX_BATCH]  body 的大小需要大于等于 1，小于等于系统支 持 最 大的大小，目前BODY_MAX_BATCH=20
     * body is not a jsonArray 客户端请求的 body 需要是文档中要求的格式
     * method not allowed  方法权限验证,验证不通过返回 method not allowed
     * quota expire  配额耗尽返回 quota expire
     */
    private String msg;
    private List<MiaoZhenRtaDataRes> result;
}
