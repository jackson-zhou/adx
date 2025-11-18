package com.dezhong.adx.rtb.manager.liuyi.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/3/29 16:11.
 */
@Data
public class LiuYiDownloadInfoRes {
    /**
     * 下载类型包名
     */
    private String appPackage;
    /**
     * 大小
     */
    private String size;
    /**
     * md5
     */
    private String md5;
}
