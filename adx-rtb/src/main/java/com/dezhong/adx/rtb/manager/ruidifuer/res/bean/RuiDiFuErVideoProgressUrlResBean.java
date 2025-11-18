package com.dezhong.adx.rtb.manager.ruidifuer.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class RuiDiFuErVideoProgressUrlResBean {
    /*	视频播放到指定秒上报列表*/
    private Integer second;
    /*	视频播放过程上报网址列表*/
    private List<String> url;
}
