package com.dezhong.adx.rtb.manager.yuesong.req.bean;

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
public class YueSongMediaReqBean {
    /*必填 	合作方 id,联系商务提供*/
    private String pid ;
    /*必填 	广告 id, 联系商务提供*/
    private String adid ;
    /*必填 	1:横幅 2：插屏 3：开屏 6: 视频 7：信息流*/
    private Integer adt ;
    /*必填 	广告位宽*/
    private Integer width ;
    /*必填 	广告位高*/
    private Integer height;
    /*必填 	应用包名*/
    private String bundle;
    /*必填 	应用名称*/
    private String appname ;
    /*必填 	应用版本*/
    private String appver;
    /*必填 是否支持Deeplink, 1:支持 0：不支持*/
    private Integer dpt ;
    /*必填 	媒体请求超时时间,单位 ms*/
    private Integer ottime;

}
