package com.dezhong.adx.rtb.manager.yunda.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/5/8 11:55.
 */
@Data
public class YunDaCreativeRes {
    /**
     * 素材id
     */
    private String cid;
    /**
     * 素材类型，1=图片，2=视频，3=图文
     */
    private Integer ctype;
    /**
     * 视频素材
     */
    private YunDaVideoRes video;
    /**
     * 图片素材
     */
    private List<YunDaImageRes> imgs;
    /**
     * icon图标信息
     */
    private YunDaImageRes icon;
    /**
     * 标题
     */
    private String title;
    /**
     * 描述
     */
    private String desc;
    /**
     * 按钮文案
     */
    private String button;
    /**
     * 广告品牌
     */
    private String brand;
}
