package com.dezhong.adx.rtb.controller.hupu.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HuPuLinkBeanRes {
    /** 点击目标URL */
    private String ldp;
    /** 0:普通链接；1：iOS下载地址；2：安卓下载地址；3：需二次请求下载类型 */
    private Integer ldptype;
    /** deep link地址。目前只移动APP，dp跳转失败会使用ldp进行跳转 */
    private String dp;
}
