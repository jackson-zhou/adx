package com.dezhong.adx.rtb.manager.zixuan.res;

import com.dezhong.adx.rtb.manager.zixuan.res.bean.ZiXuanAdRes;
import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class ZiXuanRes {

    /** 返回本次请求的唯一标识 */
    private String id;
    /** 0:成功，1:无广告，2:错误 */
    private Integer code;
    /** 响应信息，错误时则返回错误原因 */
    private String message;
    /** 广告信息，一般情况下返回1个 */
    private List<ZiXuanAdRes> ads;
    /** 价格单位；USD:美元，CNY:人民币默认:CNY*/
    private String cur;
}
