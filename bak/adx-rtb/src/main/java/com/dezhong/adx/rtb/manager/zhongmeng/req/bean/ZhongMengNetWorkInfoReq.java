package com.dezhong.adx.rtb.manager.zhongmeng.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/11/27 15:16.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ZhongMengNetWorkInfoReq {
    /**
     * 系统webview的user-agent
     */
    private String ua;
    /**
     * 终端的真实IP地址，禁止服务器ip
     */
    private String ip;
    /**
     * ip地址类型：【0:ipv4；1:ipv6】
     * 默认:0
     */
    private Integer ipType;
    /**
     * 是否是Https环境：【0:不是；1:是】
     * 默认:0
     */
    private Integer httpType;
}
