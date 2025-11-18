package com.dezhong.adx.rtb.manager.yuesong.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/19
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueSongVideoResBean {
    /*	是 	视频地址*/
    private String vurl ;
    /*	是 	视频时长*/
    private Integer vtime ;
    /*	是 	视频类型0 普通,1 激励*/
    private Integer vtype ;
    /*	是 	推广 ID*/
    private Long capId ;
    /*	是 	应用平均分*/
    private Float rat ;
    /*	是 	应用评价数*/
    private Integer ratingCnt ;
    /*	是 	应用图标*/
    private String appIcon ;
    /*	是 	应用名称*/
    private String appname ;
    /*	是 	推广应用包名*/
    private String pack ;
    /*	是 	视频相关上报*/
    private YueSongVideoTrackingResBean videoTracking ;

}
