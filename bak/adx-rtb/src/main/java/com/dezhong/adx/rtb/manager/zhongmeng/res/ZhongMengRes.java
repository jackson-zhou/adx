package com.dezhong.adx.rtb.manager.zhongmeng.res;

import com.dezhong.adx.rtb.manager.zhongmeng.res.bean.ZhongMengMultiAdItemRes;
import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/11/27 15:11.
 */
@Data
public class ZhongMengRes {
    /**
     * 响应码：
     * 0:正常
     * 201000:无广告填充
     */
    private Integer errorCode;
    /**
     * 响应描述
     */
    private String errMsg;
    /**
     * 请求id
     */
    private String requestId;
    /**
     * 广告法规定广告需要标识’广告’字样,字体图片地址,若不提供该字段,展示广告不需要
     * 展示该数据图标
     */
    private String adtext;
    /**
     * 广告提供商图片地址,若不提供该字段,展示广告不需要展
     * 示该数据图标
     */
    private String adlogo;
    /**
     * 广告数据
     */
    private List<ZhongMengMultiAdItemRes> ads;
}
