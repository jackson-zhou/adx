package com.dezhong.adx.rtb.manager.yuanjie.res;

import com.dezhong.adx.rtb.manager.yuanjie.res.bean.YuanJieResultRes;
import lombok.Data;

/**
 * @author by szl on 2023/3/2 16:19.
 */
@Data
public class YuanJieRes {
    /**
     * 消息，返回正常 ok，返回异常 fail
     */
    private String msg;
    /**
     * 返回结果对像
     */
    private YuanJieResultRes result;
}
