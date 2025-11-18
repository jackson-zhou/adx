package com.dezhong.adx.rtb.manager.pdd;

import com.alibaba.fastjson.JSON;
import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2022/05/12.
 */
@Data
public class PddConfig {
    private String adx_secret;
    private String adxId;
    private List<String> template_ids;

    public static void main(String[] args) {
        PddConfig pddConfig = JSON.parseObject("{'appId':'123', 'adx_secret':'xxxxxxxxxxxxx', 'adxId':321, 'template_ids':['1','2','3']}", PddConfig.class);
        System.out.println(pddConfig);
    }
}
