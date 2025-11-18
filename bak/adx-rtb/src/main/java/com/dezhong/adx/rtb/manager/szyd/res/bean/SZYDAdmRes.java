package com.dezhong.adx.rtb.manager.szyd.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2024/1/3 10:11.
 */
@Data
public class SZYDAdmRes {
    /**
     * 序号
     */
    private String id;
    /**
     * 图⽚素材，查看 Image 对象
     */
    private List<SZYDImageRes> img;
    /**
     * 视频素材，查看 Video 对象
     */
    private SZYDVideoRes video;
    /**
     * 返回标题
     */
    private String title;
    /**
     * 返回描述
     */
    private String desc;
    /**
     * 按钮⽂案
     */
    private String button;
    /**
     * 图标地址
     */
    private String icon;

}
