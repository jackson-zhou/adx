package com.adx.rtb.util;

import lombok.extern.slf4j.Slf4j;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * DoubleClick 价格加密工具
 * 迁移自旧代码的 DoubleClickCrypto
 * 用于优选等DSP的价格加密
 */
@Slf4j
public class DoubleClickCrypto {

    private static final String KEY_ALGORITHM = "HmacSHA1";
    private static final int INITV_SIZE = 16;
    private static final int PAYLOAD_BASE = INITV_SIZE;
    private static final int SIGNATURE_SIZE = 4;
    private static final int OVERHEAD_SIZE = INITV_SIZE + SIGNATURE_SIZE;
    private static final int PAYLOAD_SIZE = 8;
    private static final int MICROS_PER_CURRENCY_UNIT = 1_000_000;

    private final Keys keys;

    public DoubleClickCrypto(Keys keys) {
        this.keys = keys;
    }

    /**
     * 加密密钥和完整性密钥
     */
    public static class Keys {
        private final byte[] encryptionKey;
        private final byte[] integrityKey;

        public Keys(byte[] encryptionKey, byte[] integrityKey) {
            this.encryptionKey = encryptionKey;
            this.integrityKey = integrityKey;
        }

        public Keys(String encryptionKeyBase64, String integrityKeyBase64) throws InvalidKeyException {
            try {
                this.encryptionKey = Base64.getUrlDecoder().decode(encryptionKeyBase64);
                this.integrityKey = Base64.getUrlDecoder().decode(integrityKeyBase64);
            } catch (IllegalArgumentException e) {
                throw new InvalidKeyException("Invalid base64 key", e);
            }
        }

        public byte[] getEncryptionKey() {
            return encryptionKey;
        }

        public byte[] getIntegrityKey() {
            return integrityKey;
        }
    }

    /**
     * 价格加密类
     */
    public static class Price {
        private final DoubleClickCrypto crypto;

        public Price(Keys keys) {
            this.crypto = new DoubleClickCrypto(keys);
        }

        /**
         * 加密并编码价格（微单位）
         */
        public String encodePriceMicros(long priceMicros, byte[] initVector) {
            try {
                byte[] encrypted = encryptPriceMicros(priceMicros, initVector);
                return crypto.encode(encrypted);
            } catch (Exception e) {
                log.error("价格加密失败", e);
                return null;
            }
        }

        /**
         * 加密价格（微单位）
         */
        private byte[] encryptPriceMicros(long priceMicros, byte[] initVector) {
            byte[] plainData = crypto.initPlainData(PAYLOAD_SIZE, initVector);
            ByteBuffer.wrap(plainData).putLong(PAYLOAD_BASE, priceMicros);
            return crypto.encrypt(plainData);
        }

        /**
         * 加密并编码价格（BigDecimal）
         */
        public String encodePrice(java.math.BigDecimal price, byte[] initVector) {
            if (price == null) {
                return null;
            }
            long priceMicros = price.multiply(new java.math.BigDecimal(MICROS_PER_CURRENCY_UNIT)).longValue();
            return encodePriceMicros(priceMicros, initVector);
        }
    }

    /**
     * 初始化明文数据
     */
    private byte[] initPlainData(int payloadSize, byte[] initVector) {
        byte[] plainData = new byte[OVERHEAD_SIZE + payloadSize];
        if (initVector != null && initVector.length >= INITV_SIZE) {
            System.arraycopy(initVector, 0, plainData, 0, INITV_SIZE);
        } else {
            // 生成默认初始化向量
            byte[] defaultIv = new byte[INITV_SIZE];
            java.util.Random random = new java.util.Random();
            random.nextBytes(defaultIv);
            System.arraycopy(defaultIv, 0, plainData, 0, INITV_SIZE);
        }
        return plainData;
    }

    /**
     * 加密数据
     */
    private byte[] encrypt(byte[] plainData) {
        try {
            byte[] iv = new byte[INITV_SIZE];
            System.arraycopy(plainData, 0, iv, 0, INITV_SIZE);

            // 加密
            Mac encryptionMac = Mac.getInstance(KEY_ALGORITHM);
            SecretKeySpec encryptionKeySpec = new SecretKeySpec(keys.getEncryptionKey(), KEY_ALGORITHM);
            encryptionMac.init(encryptionKeySpec);
            encryptionMac.update(iv);
            byte[] pad = new byte[PAYLOAD_SIZE];
            System.arraycopy(encryptionMac.doFinal(), 0, pad, 0, Math.min(PAYLOAD_SIZE, encryptionMac.doFinal().length));

            // XOR加密
            for (int i = 0; i < PAYLOAD_SIZE; i++) {
                plainData[PAYLOAD_BASE + i] ^= pad[i];
            }

            // 完整性签名
            Mac integrityMac = Mac.getInstance(KEY_ALGORITHM);
            SecretKeySpec integrityKeySpec = new SecretKeySpec(keys.getIntegrityKey(), KEY_ALGORITHM);
            integrityMac.init(integrityKeySpec);
            integrityMac.update(plainData, PAYLOAD_BASE, PAYLOAD_SIZE);
            integrityMac.update(iv);
            byte[] signature = new byte[SIGNATURE_SIZE];
            System.arraycopy(integrityMac.doFinal(), 0, signature, 0, SIGNATURE_SIZE);

            // 组合最终数据
            byte[] result = new byte[OVERHEAD_SIZE + PAYLOAD_SIZE];
            System.arraycopy(plainData, 0, result, 0, INITV_SIZE);
            System.arraycopy(plainData, PAYLOAD_BASE, result, INITV_SIZE, PAYLOAD_SIZE);
            System.arraycopy(signature, 0, result, INITV_SIZE + PAYLOAD_SIZE, SIGNATURE_SIZE);

            return result;
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            log.error("加密失败", e);
            throw new RuntimeException("加密失败", e);
        }
    }

    /**
     * 编码为WebSafe Base64
     */
    private String encode(byte[] data) {
        String base64 = Base64.getEncoder().encodeToString(data);
        return base64.replace('+', '-').replace('/', '_').replaceAll("=", "");
    }
}

