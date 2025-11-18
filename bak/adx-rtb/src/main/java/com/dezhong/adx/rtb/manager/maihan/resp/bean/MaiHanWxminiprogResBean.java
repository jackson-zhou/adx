package com.dezhong.adx.rtb.manager.maihan.resp.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/25
 */
@Data
@AllArgsConstructor
@Accessors(chain = true)
@Builder
public class MaiHanWxminiprogResBean {
    /*	应用AppID*/
    private String app_id;
    /*	小程序原始ID*/
    private String prog_id;
    /*	小程序调起页面的路径*/
    private String path;
    /*	小程序类型 0: 正式版 1: 开发版 2: 体验版 默认: 0*/
    private Integer minip_type;
}
