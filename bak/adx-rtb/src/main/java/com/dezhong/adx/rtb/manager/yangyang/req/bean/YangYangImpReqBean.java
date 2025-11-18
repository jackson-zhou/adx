package com.dezhong.adx.rtb.manager.yangyang.req.bean;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Data
@Builder
@Accessors(chain = true)
public class YangYangImpReqBean {
    /*	是	本次流量售卖位置的真实宽度数值信息，单位：像素*/
    private Integer aw;
    /*	是	本次流量售卖位置的真实高度数值信息，单位：像素*/
    private Integer ah;
    /*	是	广告类型，1：开屏；2：Banner；3：信息流；4：插屏；5：普通视频；6：激励视频*/
    private Integer ad_type;
    /*	否	如果是广告视频，最大视频大小，单位kb*/
        private Integer size;
    /*	否	视频最大时长，单位秒*/
    private Integer max_duration;
    /*	否	视频最小时长，单位秒*/
    private Integer min_duration;
}
