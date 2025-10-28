package com.dezhong.adx.rtb.manager.liuyi.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/3/29 16:01.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LiuYiAdslotInfoReq {
    /**
     * 广告位id(在广告平台申请)
     */
    private String id;
    /**
     * 广告位宽度
     */
    private Integer width;
    /**
     * 广告位高度
     */
    private Integer height;
    /**
     * 原生广告位取值不超过 10；其它广告位只能填 1；
     */
    private Integer adCount;
    /**
     * 最近曝光过的广告Id列表
     */
    private List<String> lastAdIds;
    /**
     * 底价，单位:元/千次曝 光
     */
    private float bidfloor;
    /**
     * 搜索广告位必须，关键字列表
     */
    private List<String> searchWords;
    /**
     * 按包名请求广告必需 ，pkg1,pkg2,pkg3…
     */
    private String pkgs;
    /**
     * 广告位类型: 0:贴片 1:信息流 2:开机屏 3:暂停广告
     */
    private Integer adType;
}
