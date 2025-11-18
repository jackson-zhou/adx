package com.dezhong.adx.rtb.controller.fangge.res.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/3/13 18:15.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FangGeBidRes {
    /**
     * dsp⽣成的bid id，⽤于追踪或打log
     */
    private String id;
    /**
     * bid request中对应的Imp对象id
     */
    private String impid;
    /**
     * 0 h5;1 下载;2 deeplink;3 ⼩程序
     */
    private Integer support_action;
    /**
     * 素材唯⼀id，此id在⼀次⼴告投放中与素材绑定，同⼀素材组合 下唯⼀.
     */
    private String creative_id;
    /**
     * 竞价价格,单位分/CPM，实际成交价⻅价格宏
     */
    private Integer price;
    /**
     * deal ID，对应请求Deal中的⼀个.  PD/PDB订单必须回复
     */
    private String deal;
    /**
     * PDB、PD模式必选
     */
    private String dealid;
    /**
     * 竞价成功通知url，⽀持宏替换
     */
    private String nurl;
    /**
     * app下载类应⽤可能包含的推⼴信息
     */
    private FangGeAppRes app;
    /**
     * ⼴告物料，Native对象，该字段不为空
     */
    @JSONField(name = "native")
    private FangGeNativeRes nativex;
    /**
     * 监测链接
     */
    private FangGeTrackingRes tracking;
}
