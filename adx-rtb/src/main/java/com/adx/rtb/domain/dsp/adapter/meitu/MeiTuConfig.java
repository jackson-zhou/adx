package com.adx.rtb.domain.dsp.adapter.meitu;

import lombok.Data;

/**
 * 美图配置
 * 从 dspSlotExt 中解析
 */
@Data
public class MeiTuConfig {
    private String auth_id;
    private String app_id;
    private String privKey;
}

