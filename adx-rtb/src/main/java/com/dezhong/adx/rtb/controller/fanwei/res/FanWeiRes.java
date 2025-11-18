package com.dezhong.adx.rtb.controller.fanwei.res;

import com.dezhong.adx.rtb.controller.fanwei.res.bean.FanWeiBidRes;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/3/7 11:20.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FanWeiRes {
    /**
     * 竞价说明，定义见2.2.1.3
     */
    private Integer code;
    /**
     * 竞价id，对应请求中的请求id
     */
    private String rid;
    /**
     * 返回的广告信息，见Bid对象
     */
    private List<FanWeiBidRes> bid;
    /**
     * 服务器处理时间，单位ms
     */
    private Integer process_time;
    /**
     * 错误信息提示，用于联调
     */
    private String error_message;
}
