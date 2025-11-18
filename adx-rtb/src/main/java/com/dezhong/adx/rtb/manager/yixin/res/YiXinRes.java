package com.dezhong.adx.rtb.manager.yixin.res;

import com.dezhong.adx.rtb.manager.yixin.res.bean.YiXinDataObjectRes;
import lombok.Data;

/**
 * @author Szl
 * @date 2022/4/20 18:14
 */
@Data
public class YiXinRes {
    /**
     * 详⻅ @6错误码
     */
    private Integer code;
    /**
     * 返回信息
     */
    private String msg;
    /**
     * ⼴告内容
     */
    private YiXinDataObjectRes data;
}
