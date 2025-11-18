package com.dezhong.adx.rtb.manager.ruidifuer.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class RuiDiFuErWebReqBean {
    /*	选填	请求页面的 URL*/
    private String url;
    /*	选填	请求页面的标题*/
    private String title;
    /*	选填	页面内容来源网址URl*/
    private String source_url;
    /*	选填	请求页面 metadata 关键字*/
    private String keywords;
    /*	选填	当前站点主域名*/
    private String domain;
}
