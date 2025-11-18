package com.dezhong.adx.rtb.manager.yixin;

import com.alibaba.csp.sentinel.util.StringUtil;
import io.micrometer.core.instrument.util.StringUtils;
import org.apache.commons.codec.digest.DigestUtils;

import java.util.*;

/**
 * @author by cjf on 2023/02/01.
 */
public class CheckSumBuilder {
    /**
     * ⼊⼝ - 常规⽣成签名调⽤此⽅法即可
     */
    public static String getCheckSum(String openid, String nonce, String timestamp,
                                     String clientType, String clientVersion, String apiVersion, String deviceId, String
                                             requestBody, String appSecret) {
        return getCheckSum(new HashMap<>(), openid, nonce, timestamp, clientType,
                clientVersion, apiVersion, deviceId, requestBody, appSecret);
    }

    /**
     * 按照⾃然序拼接输⼊的⾮空参数
     *
     * @return 待签名⽤的source
     * @see Arrays#sort(Object[]) - ⾃然序算法参考
     */
    public static String sourcex(String... params) {
        if (params == null) {
            throw new IllegalArgumentException("params required");
        }
        List<String> validParams = new ArrayList<>();
        for (String param : params) {
            validParams.add(StringUtil.trimToEmpty(param));
        }
        String[] validParamArr = validParams.toArray(new String[0]);
        Arrays.sort(validParamArr);// natual order
        StringBuilder sb = new StringBuilder();
        for (String s : validParamArr) {
            sb.append(s);
        }
        return sb.toString();
    }

    public static String source(Map<String, String[]> parameterMap, String openid,
                                String nonce, String timestamp, String clientType, String clientVersion, String
                                        apiVersion, String deviceId, String requestBody, String appSecret) {
        List<String> params = new ArrayList<>();
        if (parameterMap != null) {
            Set<String> paramKeys = parameterMap.keySet();
            for (String paramKey : paramKeys) {
                String[] arr = parameterMap.get(paramKey);
                if (arr == null) {
                    continue;
                }
                for (String str : arr) {
                    if (str != null) {
                        params.add(str);
                    }
                }
            }
        }
        String bodySign = StringUtils.isNotEmpty(requestBody) ?
                DigestUtils.md5Hex(requestBody) : "";
        params.add(appSecret);
        params.add(openid);
        params.add(bodySign);
        params.add(nonce);
        params.add(timestamp);
        params.add(clientType);
        params.add(clientVersion);
        params.add(deviceId);
        params.add(apiVersion);
        return CheckSumBuilder.sourcex(params.toArray(new String[0]));
    }

    /**
     * 对source进⾏sha256签名
     */
    public static String sign(String source) {
        return DigestUtils.sha256Hex(source);
    }

    public static String getCheckSum(Map<String, String[]> parameterMap, String openid,
                                     String nonce, String timestamp, String clientType, String clientVersion, String
                                             apiVersion, String deviceId, String requestBody, String appSecret) {
        String source = CheckSumBuilder.source(parameterMap, openid, nonce, timestamp,
                clientType, clientVersion, apiVersion, deviceId, requestBody, appSecret);
        return CheckSumBuilder.sign(source);
    }
}
