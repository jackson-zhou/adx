package com.dezhong.adx.rtb.manager.xiguawuxiannew.res;

import com.dezhong.adx.rtb.manager.xiguawuxiannew.res.bean.XiGuaWuXianDataRes;
import lombok.Data;

/**
 * @author zby  2023/2/1 11:28
 */
@Data
public class XiGuaWuXianRes {
    /**
     * 返回结果0成功，其它失败
     */
    private Integer result;
    /**
     * 返回广告对象
     */
    private XiGuaWuXianDataRes data;
    /**
     * 	返回结果说明
     */
    private String msg;
    /**
     * 返回请求的唯一id
     */
    private String reqid;

}
