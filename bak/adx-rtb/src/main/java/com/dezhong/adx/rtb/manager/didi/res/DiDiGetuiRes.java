package com.dezhong.adx.rtb.manager.didi.res;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * @author by cjf on 2022/06/02.
 */
@Data
public class DiDiGetuiRes {

    /** 登陆结果,0为成功 */
    private String code;
    /**  登录标识 */
    private Map<String, List<String>> data;
    /** 异常信息 */
    private String msg;
    /** 个推可识别标识（如果是OTT则不返回此字段）gt为0，意为：个推无法识别此ID或未加载相关的人群包；gt为1，意为：个推可以识别此ID; */
    private String gt;
}
