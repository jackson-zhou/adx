package com.dezhong.adx.rtb.controller.fanwei.req.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/7 11:22.
 */
@Data
public class FanWeiAppReq {
    /**
     * 应用市场id
     */
    private String appid;
    /**
     * app名称
     */
    private String name;
    /**
     * app包名
     */
    @JSONField(name = "package")
    private String packagex;
    /**
     * App版本号
     */
    private String version;
}
