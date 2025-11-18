package com.dezhong.adx.rtb.util;

import org.apache.commons.codec.binary.Base64;

import javax.crypto.Cipher;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

public class RSAEncryptUtil {



    /**
     * 公钥加密
     *
     * @param content   内容
     * @param publicKeyString 公钥
     * @return 加密后的密文
     * @throws Exception 异常信息
     */
    public static String encrypt(String content, String publicKeyString) throws Exception {
        //base64编码的公钥
        // 解码公钥字符串
        byte[] decodedPublicKeyBytes = java.util.Base64.getDecoder().decode(publicKeyString);

        // 创建X509EncodedKeySpec对象
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(decodedPublicKeyBytes);

        // 使用RSA算法初始化KeyFactory
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");

        // 生成公钥对象
        PublicKey publicKey = keyFactory.generatePublic(keySpec);

        // 使用公钥加密数据
        byte[] encryptedBytes = encryptRSA(content.getBytes(StandardCharsets.UTF_8), publicKey);

        // 将加密后的数据进行Base64编码
        String base64Encoded = java.util.Base64.getEncoder().encodeToString(encryptedBytes);

        // 对Base64编码后的数据进行URL编码
        return URLEncoder.encode(base64Encoded, "UTF-8");
    }

    public static byte[] encryptRSA(byte[] data, PublicKey publicKey) throws Exception {
        // 初始化加密器
        javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("RSA");
        cipher.init(javax.crypto.Cipher.ENCRYPT_MODE, publicKey);

        // 加密数据
        return cipher.doFinal(data);
    }

    /**
     * 私钥解密
     *
     * @param content    内容
     * @param privateKey 私钥
     * @return 解密后的字符串
     * @throws Exception 异常
     */
    public static String decrypt(String content, String privateKey) throws Exception {
        byte[] inputByte = Base64.decodeBase64(content.getBytes(StandardCharsets.UTF_8));
        byte[] decoded = Base64.decodeBase64(privateKey);
        RSAPrivateKey priKey = (RSAPrivateKey) KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(decoded));
        //RSA解密
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, priKey);
        return new String(cipher.doFinal(inputByte));
    }

    /**
     * 随机生成密钥对
     */
    public static KeyPair genKeyPair() throws Exception {
        // KeyPairGenerator类用于生成公钥和私钥对，基于RSA算法生成对象
        KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance("RSA");
        keyPairGen.initialize(512, new SecureRandom());
        return keyPairGen.generateKeyPair();
    }


}
