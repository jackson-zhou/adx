package com.dezhong.adx.rtb.manager.youdao.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2024/03/01.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouDaoImageInfoResBean {
    private String url;
    private Integer width;
    private Integer height;
}
