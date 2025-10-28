package com.dezhong.adx.rtb.manager.yixin.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/4/20 18:18
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class YiXinAdRequestImpReq {
    /**
     * 位置⾼度
     */
    private Integer height;
    /**
     * 位置宽度
     */
    private Integer width;
    /**
     * 信息流类型⽐传 标识同⼀个信息流⼴告位在当前频道下，从上拉、从 下拉发起⼴告请求的次数。⼴告位的第⼀次请求编号为1；若之后从下 ⽅加载数据过程中（⼿指上滑），触发该⼴告位的请求从2开始编号，    不断递加；若之后从上⽅加载数据过程中
     * （⼿指下滑），触发该⼴告位    的请求从2开始编号，不断递减。
     */
    private Integer req_times;
    /**
     * app名
     */
    private String app_name;
    /**
     * app版本
     */
    private String app_version;
    /**
     * app包名
     */
    private String app_package_name;
    /**
     * 站点ID
     */
    private String web_id;
    /**
     * 站点名称
     */
    private String web_name;
    /**
     * 站点域名
     */
    private String web_domain;
    /**
     * refer
     */
    private String ref;
    /**
     * 当前⻚⾯URL
     */
    private String page;

    /** app版本号（例：20） */
    private Integer app_version_code;
    /** ⼚商应⽤商店版本号(vivo，⼩⽶，华为，oppo等⼚商应⽤ */
    private String store_ver;
    /** 渲染方式 1 自渲染，2 广现联盟渲染 */
    private Integer render_mode;
    /** 此次曝光的点击策略 0：全局可点，1：局部可点 */
    private Integer click_strategy;
    /** 底价 */
    private Integer bidfloor;
}
