package com.dezhong.adx.rtb.manager.yueke.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeNativeReqBean {
    /* N OPEN-RTB 原生广告请求协议版本编号, 默认:1.2*/
    private String version;
    /* Y 原生广告信息，该集合不能为空，至少存在一项*/
    private List<YueKeAssetsReqBean> assets;
}
