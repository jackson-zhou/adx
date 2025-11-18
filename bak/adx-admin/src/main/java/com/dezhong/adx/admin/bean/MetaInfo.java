package com.dezhong.adx.admin.bean;

import com.dezhong.adx.admin.util.StringUtil;
import lombok.Data;

import java.math.BigInteger;

/**
 * Author: dreamer-1
 * Date: 2018/5/7
 * Time: 16:30
 * Description: 多媒体数据（包含图片，视频）的基本信息类
 */
@Data
public class MetaInfo {
    /**
     * 多媒体信息的宽度，图片代表宽度，视频代表帧宽度 ，单位为px
     */
    private Integer width;
    /**
     * 多媒体信息的宽度，图片代表高度，视频代表帧高度 ，单位为px
     */
    private Integer height;
    /**
     * 多媒体的大小，指的是存储体积，单位为B
     */
    private Long size;
    /**
     * 格式
     */
    private String format;
    /**
     * 比例
     */
    private String scale;

    public String getScale() {
        if (width != 0 && height != 0) {
            BigInteger bigW = new BigInteger(width.toString());
            BigInteger bigH = new BigInteger(height.toString());
            BigInteger bigN = bigW.gcd(bigH);
            return bigW.divide(bigN) + ":" + bigH.divide(bigN);
        }
        return "";
    }

    public String getFormat(){
        if(StringUtil.isEmpty(format)){
            return format;
        }
        return format.toLowerCase();
    }

}
