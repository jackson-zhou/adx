package com.adx.rtb.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 网络请求工具类
 * 迁移自旧代码的 NetUtil
 */
@Slf4j
@Component
public class NetUtil {

    private static final RestTemplate restTemplate;
    private static final ObjectMapper objectMapper = new ObjectMapper();

    static {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout((int) TimeUnit.SECONDS.toMillis(5));
        factory.setReadTimeout((int) TimeUnit.MILLISECONDS.toMillis(200));
        restTemplate = new RestTemplate(factory);
    }

    /**
     * HTTP POST 请求（JSON）
     */
    public static String httpPost(String dspName, String url, Object parameter, Map<String, String> headers) {
        long startTime = System.currentTimeMillis();
        try {
            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.setContentType(MediaType.APPLICATION_JSON);
            if (headers != null) {
                headers.forEach(httpHeaders::set);
            }

            String body = objectMapper.writeValueAsString(parameter);
            HttpEntity<String> entity = new HttpEntity<>(body, httpHeaders);
            
            ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);
            long endTime = System.currentTimeMillis() - startTime;
            
            if (endTime > 200) {
                log.warn("调用API 花费时间(单位：毫秒)：{}, url:{}", endTime, url.length() > 20 ? url.substring(0, 20) : url);
            }
            
            if (response.getStatusCode().is2xxSuccessful()) {
                return response.getBody();
            } else {
                log.error("POST 请求调用失败: code:{}, url:{}", response.getStatusCode(), url);
                return null;
            }
        } catch (Exception e) {
            log.error("POST 请求异常: url:{}, message:{}", url, e.getMessage(), e);
            return null;
        }
    }

    /**
     * HTTP GET 请求
     */
    public static String httpGet(String dspName, String url, Map<String, Object> parameter, Map<String, Object> header) {
        long startTime = System.currentTimeMillis();
        try {
            HttpHeaders httpHeaders = new HttpHeaders();
            if (header != null) {
                header.forEach((key, value) -> httpHeaders.set(key, String.valueOf(value)));
            }

            // 构建URL参数
            if (parameter != null && !parameter.isEmpty()) {
                StringBuilder urlBuilder = new StringBuilder(url);
                if (!url.contains("?")) {
                    urlBuilder.append("?");
                } else {
                    urlBuilder.append("&");
                }
                parameter.forEach((key, value) -> {
                    if (value != null) {
                        urlBuilder.append(key).append("=").append(value).append("&");
                    }
                });
                url = urlBuilder.toString();
                if (url.endsWith("&")) {
                    url = url.substring(0, url.length() - 1);
                }
            }

            HttpEntity<String> entity = new HttpEntity<>(httpHeaders);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
            
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 200) {
                log.warn("调用API 花费时间(单位：毫秒)：{}, url:{}", endTime, url.length() > 20 ? url.substring(0, 20) : url);
            }
            
            if (response.getStatusCode().is2xxSuccessful()) {
                return response.getBody();
            } else {
                log.error("GET 请求调用失败: code:{}, url:{}", response.getStatusCode(), url);
                return null;
            }
        } catch (Exception e) {
            log.error("GET 请求异常: url:{}, message:{}", url, e.getMessage(), e);
            return null;
        }
    }

    /**
     * HTTP POST 请求（Protobuf）
     */
    public static byte[] protobuf(String dspName, String url, byte[] requestBody, Map<String, String> headers) {
        long startTime = System.currentTimeMillis();
        try {
            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            if (headers != null) {
                headers.forEach(httpHeaders::set);
            }

            HttpEntity<byte[]> entity = new HttpEntity<>(requestBody, httpHeaders);
            ResponseEntity<byte[]> response = restTemplate.postForEntity(url, entity, byte[].class);
            
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 200) {
                log.warn("调用API 花费时间(单位：毫秒)：{}, url:{}", endTime, url.length() > 20 ? url.substring(0, 20) : url);
            }
            
            if (response.getStatusCode().is2xxSuccessful()) {
                return response.getBody();
            } else {
                log.error("Protobuf 请求调用失败: code:{}, url:{}", response.getStatusCode(), url);
                return null;
            }
        } catch (Exception e) {
            log.error("Protobuf 请求异常: url:{}, message:{}", url, e.getMessage(), e);
            return null;
        }
    }

    /**
     * HTTP POST 请求（Protobuf，带Token）
     * 用于多盟等需要Token header的DSP
     */
    public static byte[] protobufWithToken(String dspName, String url, byte[] requestBody, String contentType, String tokenName, String tokenValue) {
        long startTime = System.currentTimeMillis();
        try {
            HttpHeaders httpHeaders = new HttpHeaders();
            if (StringUtils.hasText(contentType)) {
                httpHeaders.setContentType(MediaType.parseMediaType(contentType));
            } else {
                httpHeaders.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            }
            if (StringUtils.hasText(tokenName) && StringUtils.hasText(tokenValue)) {
                httpHeaders.set(tokenName, tokenValue);
            }

            HttpEntity<byte[]> entity = new HttpEntity<>(requestBody, httpHeaders);
            ResponseEntity<byte[]> response = restTemplate.postForEntity(url, entity, byte[].class);
            
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 200) {
                log.warn("调用API 花费时间(单位：毫秒)：{}, url:{}", endTime, url.length() > 20 ? url.substring(0, 20) : url);
            }
            
            if (response.getStatusCode().is2xxSuccessful()) {
                return response.getBody();
            } else {
                log.error("Protobuf 请求调用失败: code:{}, url:{}", response.getStatusCode(), url);
                return null;
            }
        } catch (Exception e) {
            log.error("Protobuf 请求异常: url:{}, message:{}", url, e.getMessage(), e);
            return null;
        }
    }
}

