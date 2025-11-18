package com.dezhong.adx.rtb.manager.pdd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PddUserReq {
    /**
     * 在媒体广告平台系统内的用户 id
     */
    private String id;
    /**
     * 性别, 不填代表未知 附录 6.5
     */
    private String gender;
    /**
     * 在媒体广告平台系统内的用户标签 (1:已经安装拼多多 APP，0:未安装)
     */
    private List<String> tag_id;
    /**
     * 在媒体广告平台系统内的用户年龄
     */
    private String age;
    /**
     * 消费水平(high:高、middle:中、low:低)
     */
    private String consume_level;
}
