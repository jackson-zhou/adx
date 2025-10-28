package com.dezhong.adx.rtb.manager.hongtudongli.res.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @author by szl on 2022/11/22 18:03.
 */
@Data
public class HongTuDongLiAppRes {
    /**
     * 待安装应用大小
     */
    private Integer size;
    /**
     * 待安装应用签名
     */
    private String md5;
    /**
     * 待安装应用的图标信息
     */
    private String icon;
    /**
     * 待安装应用的包名
     */
    @JSONField(name = "package")
    private String packagex;
    /**
     * 待安装应用的版本
     */
    private String version;
    /**
     * 待安装应用的名称
     */
    private String name;
}
