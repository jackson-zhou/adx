package com.dezhong.adx.rtb.manager.kuaishou;

import lombok.Data;

/**
 * @author Szl
 * @date 2022/5/24 10:28
 */
@Data
public class KuaiShouConfig {
    /**
     * 应用编号
     */
    private String appid;
    /**
     * 密钥
     */
    private String key;
    /**
     * 加密方式：不加密、加密
     */
    private String encryptionMode;
}
