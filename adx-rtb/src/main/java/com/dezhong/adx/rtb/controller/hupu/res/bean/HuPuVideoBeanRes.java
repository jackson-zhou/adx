package com.dezhong.adx.rtb.controller.hupu.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HuPuVideoBeanRes {

    /** 素材URL */
    private String url;
    /** 素材文件类型（jpg/png/mp4 等） */
    private String type;
    /** 素材尺寸宽度 */
    private Integer width;
    /** 素材尺寸高度 */
    private Integer height;
    /** 视频广告宽度 */
    private Integer duration;
    /** 视频广告文件大小（B） */
    private Long size;
}
