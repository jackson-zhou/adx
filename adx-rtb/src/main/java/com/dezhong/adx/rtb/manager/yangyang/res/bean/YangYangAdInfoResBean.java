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
public class YangYangAdInfoResBean {
    /*	否	广告小图标*/
    private String icon;
    /*	否	广告标题*/
    private String title;
    /*	否	广告描述*/
    private String desc;
}
