package com.dezhong.adx.rtb.manager.yangyang.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YangYangWxMiniResBean {
    /*	否	微信小程序原始账号ID*/
    private String wx_gid;
    /*	否	微信小程序页面地址*/
    private String wx_path;
}
