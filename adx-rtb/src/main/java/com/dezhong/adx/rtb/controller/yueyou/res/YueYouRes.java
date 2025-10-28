package com.dezhong.adx.rtb.controller.yueyou.res;

import com.dezhong.adx.rtb.controller.yueyou.res.bean.YueYouAdContentListRes;
import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/10/25 17:15.
 */
@Data
public class YueYouRes {
    /**
     * 请求是否成功，true 为成功。
     */
    private Boolean flag;
    /**
     * 错误码，	接口方自行定义，eg:有广告 0;无广告 1;服务异常 3，等
     */
    private Integer code;
    /**
     * 错误描述信息
     */
    private String message;
    /**
     * 广告数据
     */
    private List<YueYouAdContentListRes> data;
}
