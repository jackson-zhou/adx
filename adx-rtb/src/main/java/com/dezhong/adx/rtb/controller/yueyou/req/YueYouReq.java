package com.dezhong.adx.rtb.controller.yueyou.req;

import com.dezhong.adx.rtb.controller.yueyou.req.bean.YueYouAppReq;
import com.dezhong.adx.rtb.controller.yueyou.req.bean.YueYouDeviceReq;
import com.dezhong.adx.rtb.controller.yueyou.req.bean.YueYouImpReq;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/25 16:36.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YueYouReq {
    /**
     * 请求 id，本次请求唯一标识，用于日志追踪
     */
    private String requestid;
    /**
     * 广告位 id
     */
    private String placeid;
    /**
     * 底价，单位分
     */
    private Integer bidfloor;
    /**
     * 竞价方式 0:固定价格流量 1:RTB 竞价模式 2:PD 模式 3:PD+RTB 模式	支持 RTB、PD 模式
     */
    private Integer bidtype;
    /**
     * app 对象，媒体的 app 信息
     */
    private YueYouAppReq app;
    /**
     * imp 对象，此次曝光的信息（目前仅支持一个）
     */
    private YueYouImpReq imp;
    /**
     * device 对象，描述设备信息
     */
    private YueYouDeviceReq device;
}
