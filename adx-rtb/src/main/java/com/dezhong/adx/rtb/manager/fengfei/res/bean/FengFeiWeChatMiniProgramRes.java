package com.dezhong.adx.rtb.manager.fengfei.res.bean;

import lombok.Data;

/**
 * @author by szl Created on 2022/11/21 12:01.
 */
@Data
public class FengFeiWeChatMiniProgramRes {
    /**
     * 小程序广告 应用appid 需要客户端接入微信 SDK
     */
    private String appId;
    /**
     * 小程序广告 小程序原始 id
     */
    private String originId;
    /**
     * 小程序广告 小程序路径
     */
    private String path;
}
