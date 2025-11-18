package com.dezhong.adx.rtb.manager.woke.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/31
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class WoKeLabelReqBean {
    /*否  播放内容的相关信息 如歌名 歌词等， 存在多个时 用英文  逗号分隔*/
    private String title;
    /*否  播放内容地址*/
    private String url;
    /*否  最终播放进度百分 比如 ：60 用户听  了 60%*/
    private String progress;
}
