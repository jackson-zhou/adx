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
public class MaiHanPosttrackingResBean {
    /*	POST上报地址*/
    private String post_url;
    /*	POST上报内容*/
    private String post_body;
    /*	POST上报时需要设置的 HTTP Header*/
    private Object headers;
}
