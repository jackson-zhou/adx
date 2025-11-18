package com.dezhong.adx.rtb.manager.microengine;

import lombok.Data;

import java.util.List;

/**
 * MicroEngine dspSlotExt 配置
 *
 * @author jackson
 */
@Data
public class MicroEngineConfig {

    /**
     * 平台分配的广告位 id，如果未配置则使用 dspSlotCode
     */
    private String slotid;
    /**
     * formid 列表
     */
    private List<Integer> formids;
    /**
     * 广告类型
     */
    private Integer adtype;
    /**
     * 素材类型
     */
    private List<Integer> ctype;
    /**
     * 交互支持类型
     */
    private List<Integer> supportInteract;
    /**
     * 素材横竖版支持
     */
    private List<Integer> supportSizeType;
    /**
     * 是否仅 https
     */
    private Integer secure;
    /**
     * MicroEngine 分配的媒体 id（用于组装请求 url）
     */
    private String mid;
    /**
     * 请求 token（如果需要传入 Header）
     */
    private String token;
    /**
     * 是否启用价格加密
     */
    private Boolean priceEncrypt;
}

