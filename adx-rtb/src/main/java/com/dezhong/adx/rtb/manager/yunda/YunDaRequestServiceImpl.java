package com.dezhong.adx.rtb.manager.yunda;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dezhong.adx.rtb.ErrorJSONRes;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.req.RequestGeneratorReq;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.yunda.req.YunDaReq;
import com.dezhong.adx.rtb.manager.yunda.res.YunDaRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

import jakarta.annotation.Resource;
import java.util.*;


/**
 * @author Szl
 * @date 2022/1/4 17:55
 */
@Component
public class YunDaRequestServiceImpl extends RequestService {
    @Resource
    private YunDaParamAdapter yunDaParamAdapter;
    private final Logger templog = LoggerFactory.getLogger("temp");

    @Override
    @SentinelResource("YunDaRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            YunDaReq requestDTO = yunDaParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("yunda slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);

            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog) {
                log.info("yunda slotId:{},code:{},res:{}", slot.getSlotId(), slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            YunDaRes reponseDTO = JSON.parseObject(content, YunDaRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && CollectionUtil.isNotEmpty(reponseDTO.getAds()) && ObjectUtil.isNotEmpty(reponseDTO.getAds().get(0)) && CollectionUtil.isNotEmpty(reponseDTO.getAds().get(0).getImp_notice_urls())) {
                adxBidResponses.add(yunDaParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[yunda] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[yunda] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    private static final String ALGORITHM = "AES/CBC/PKCS5Padding";
    private static final String KEY = "!@#_123_sda_12!_";
    private static final String IV = "ABCDEF1234567890";
    private static final char[] BASE64_ENCODE_CHARS = new char[]{'A', 'B'
            , 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P',
            'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd',
            'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r',
            's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5',
            '6', '7', '8', '9', '+', '/'};
    private static final byte[] BASE64_DECODE_CHARS = new byte[]{-1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56,
            57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5,
            6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23
            , 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34
            , 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51
            , -1, -1, -1, -1, -1};

    public static String encrypt(String data) {
        return encrypt(data, KEY, IV, ALGORITHM);
    }
    public static String encrypt(String data, String key, String iv, String algorithm) {
        byte[] ib = null;
        if (iv != null) {
            ib = iv.getBytes(StandardCharsets.UTF_8);
        }
        return encrypt(data.getBytes(StandardCharsets.UTF_8), key.getBytes(StandardCharsets.UTF_8), ib, algorithm);
    }

    public static String encrypt(byte[] data, byte[] key, byte[] iv, String algorithm) {
        try {
            SecretKeySpec keySpec = new SecretKeySpec(key, "AES");
            Cipher cipher = Cipher.getInstance(algorithm);
            if (iv != null) {
                cipher.init(Cipher.ENCRYPT_MODE, keySpec, new IvParameterSpec(iv));
            } else {
                cipher.init(Cipher.ENCRYPT_MODE, keySpec);
            }
            return safeUrlBase64Encode(cipher.doFinal(data));
        } catch (Exception e) {
            e.fillInStackTrace();
        }
        return null;
    }

    public static String decrypt(String data) {
        return decrypt(data, KEY, IV, ALGORITHM);
    }

    public static String decrypt(String data, String key, String iv, String algorithm) {
        byte[] ib = null;
        if (iv != null) {
            ib = iv.getBytes(StandardCharsets.UTF_8);
        }
        return new String(Objects.requireNonNull(decrypt(safeUrlBase64Decode(data), key.getBytes(StandardCharsets.UTF_8), ib, algorithm)), StandardCharsets.UTF_8);
    }

    public static byte[] decrypt(byte[] data, byte[] key, byte[] iv, String algorithm) {
        try {
            SecretKeySpec keySpec = new SecretKeySpec(key, "AES");
            Cipher cipher = Cipher.getInstance(algorithm);
            if(iv != null) {
                cipher.init(Cipher.DECRYPT_MODE, keySpec, new IvParameterSpec(iv));
            }else {
                cipher.init(Cipher.DECRYPT_MODE, keySpec);
            }
            return cipher.doFinal(data);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String safeUrlBase64Encode(byte[] data) {
        String encodeBase64 = encode(data);
        String safeBase64Str = encodeBase64.replace('+', '-');
        safeBase64Str = safeBase64Str.replace('/', '_');
        safeBase64Str = safeBase64Str.replaceAll("=", "");
        return safeBase64Str;
    }
    public static byte[] safeUrlBase64Decode(final String safeBase64Str) {
        String base64Str = safeBase64Str.replace('-', '+');
        base64Str = base64Str.replace('_', '/');
        base64Str = completeStr(base64Str);
        return decode(base64Str);
    }
    public static String completeStr(String base64Str) {
        int mod4 = base64Str.length() % 4;
        if (mod4 > 0) {
            base64Str = base64Str + "====".substring(mod4);
        }
        return base64Str;
    }

    public static String encode(byte[] data) {
        StringBuilder sb = new StringBuilder();
        int len = data.length;
        int i = 0;
        while(i < len) {
            int b1 = data[i++] & 255;
            if (i == len) {
                sb.append(BASE64_ENCODE_CHARS[b1 >>> 2]);
                sb.append(BASE64_ENCODE_CHARS[(b1 & 3) << 4]);
                sb.append("==");
                break;
            }
            int b2 = data[i++] & 255;
            int temp = (b1 & 3) << 4 | (b2 & 240) >>> 4;
            if (i == len) {
                sb.append(BASE64_ENCODE_CHARS[b1 >>> 2]);
                sb.append(BASE64_ENCODE_CHARS[temp]);
                sb.append(BASE64_ENCODE_CHARS[(b2 & 15) << 2]);
                sb.append("=");
                break;
            }
            int b3 = data[i++] & 255;
            sb.append(BASE64_ENCODE_CHARS[b1 >>> 2]);
            sb.append(BASE64_ENCODE_CHARS[temp]);
            sb.append(BASE64_ENCODE_CHARS[(b2 & 15) << 2 | (b3 &
                    192) >>> 6]);
            sb.append(BASE64_ENCODE_CHARS[b3 & 63]);
        }
        return sb.toString();
    }

    public static byte[] decode(String str) {
        StringBuilder sb = new StringBuilder();
        byte[] data = str.getBytes(StandardCharsets.US_ASCII);
        int len = data.length;
        int i = 0;
        while(i < len) {
            byte b1;
            do {
                b1 = BASE64_DECODE_CHARS[data[i++]];
            } while(i < len && b1 == -1);
            if (b1 == -1) {
                break;
            }
            byte b2;
            do {
                b2 = BASE64_DECODE_CHARS[data[i++]];
            } while(i < len && b2 == -1);
            if (b2 == -1) {
                break;
            }
            sb.append((char)(b1 << 2 | (b2 & 48) >>> 4));
            byte b3;
            do {
                b3 = data[i++];
                if (b3 == 61) {return sb.toString().getBytes(StandardCharsets.ISO_8859_1);
                }
                b3 = BASE64_DECODE_CHARS[b3];
            } while(i < len && b3 == -1);
            if (b3 == -1) {
                break;
            }
            sb.append((char)((b2 & 15) << 4 | (b3 & 60) >>> 2))
            ;
            byte b4;
            do {
                b4 = data[i++];
                if (b4 == 61) {
                    return sb.toString().getBytes(StandardCharsets.ISO_8859_1);
                }
                b4 = BASE64_DECODE_CHARS[b4];
            } while(i < len && b4 == -1);
            if (b4 == -1) {
                break;
            }
            sb.append((char)((b3 & 3) << 6 | b4));
        }
        return sb.toString().getBytes(StandardCharsets.ISO_8859_1);
    }

    public static void main(String[] args) {
        String encrypt = encrypt("0");
        System.out.println("加密: "+encrypt);
        String decrypt = decrypt(encrypt);
        System.out.println("解密: "+decrypt);
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        return encrypt(ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : "0");
    }

    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        YunDaReq requestDTO = null;
        try {
            requestDTO = JSONObject.parseObject(req.getJson(), YunDaReq.class);
            if (Objects.isNull(requestDTO)) {
                return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析成空了")));
            }
        } catch (Exception e) {
            elog.error("JSON解析错误:{}", e.getMessage(), e);
            String errorInfo = com.dezhong.adx.rtb.util.StringUtil.getErrorInfo(e);
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析错误！大概率是JSON字符串有问题！后面是具体错误信息", errorInfo)));
        }
        Map<String, String> header = new HashMap<>();
        header.put("Content-Type", "application/json;charset=utf-8");
        header.put("Accept", "application/json;charset=utf-8");
        String content = NetUtil.httpPost(req.getUserDsp().getDspName(), req.getUserDsp().getBidUrl(), requestDTO, header);
        if (StringUtil.isEmpty(content)) {
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("响应信息为空！请求有问题")));
        }
        return JSON.parseObject(content);
    }
}
