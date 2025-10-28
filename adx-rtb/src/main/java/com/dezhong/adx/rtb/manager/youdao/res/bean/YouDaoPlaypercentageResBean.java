package com.dezhong.adx.rtb.manager.youdao.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/11/14.
 */
@Data
public class YouDaoPlaypercentageResBean {
    /** :0.0 ,0.25 0.5,:0.75,1.0 */
    private Double checkpoint;
    private List<String> urls;
}
