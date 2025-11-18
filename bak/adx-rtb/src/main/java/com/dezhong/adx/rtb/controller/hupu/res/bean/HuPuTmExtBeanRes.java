package com.dezhong.adx.rtb.controller.hupu.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2022/01/12.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HuPuTmExtBeanRes {
    /** 在播放器触发检测链接url的时间点，单位为秒。 */
    private Integer t;
    /** 展示监测链接，在指定时间点t发送，包括投放引擎、客户与第三方监测链接。 */
    private String url;
}
