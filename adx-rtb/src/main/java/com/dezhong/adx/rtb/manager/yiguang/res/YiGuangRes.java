package com.dezhong.adx.rtb.manager.yiguang.res;

import com.dezhong.adx.rtb.manager.yiguang.res.bean.YiGuangImpRes;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/10/10 18:04.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YiGuangRes {
    /**
     * 状态码,200:成功,400:请求格式错误,204:⽆⼴
     * 告响应
     */
    private Integer code;
    /**
     * ⼴告响应说明，⽆⼴告时会说明原因
     */
    private String msg;
    /**
     * ⼴告信息数组,有⼴告响应时，⼀定不为空，
     * ⽆⼴告响应，该数组为空
     */
    private List<YiGuangImpRes> imp;
    /**
     * 单位秒。清单过期后展现⽆效
     */
    private Integer expiration_time;
    /**
     * 设备冷却结束时间，unix 时间戳，单位是：秒
     */
    private Integer cold_end_time;
}
