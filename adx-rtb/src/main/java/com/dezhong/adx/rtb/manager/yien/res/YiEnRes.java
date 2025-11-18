package com.dezhong.adx.rtb.manager.yien.res;

import com.dezhong.adx.rtb.manager.yien.res.bean.YiEnDataRes;
import lombok.Data;

/**
 * @author Szl Create on 2022/10/04 12:58
 */
@Data
public class YiEnRes {
    /**
     * 状态码
     */
    private Integer code;
    /**
     * 返回消息
     */
    private String msg;
    /**
     * 返回数据对象
     */
    private YiEnDataRes data;
}
