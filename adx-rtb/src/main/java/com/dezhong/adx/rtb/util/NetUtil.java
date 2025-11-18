package com.dezhong.adx.rtb.util;

import com.alibaba.fastjson.JSON;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.apache.http.*;
import org.apache.http.client.config.CookieSpecs;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.config.Registry;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.config.SocketConfig;
import org.apache.http.conn.HttpConnectionFactory;
import org.apache.http.conn.*;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.socket.ConnectionSocketFactory;
import org.apache.http.conn.socket.PlainConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.DefaultConnectionReuseStrategy;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.DefaultHttpRequestRetryHandler;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.conn.DefaultHttpResponseParserFactory;
import org.apache.http.impl.conn.ManagedHttpClientConnectionFactory;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.impl.conn.SystemDefaultDnsResolver;
import org.apache.http.impl.io.DefaultHttpRequestWriterFactory;
import org.apache.http.message.BasicHeaderElementIterator;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.protocol.HTTP;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.SocketTimeoutException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;


/**
 * 请求工具类
 *
 * @author by cjf on 2021/4/5.
 */
public class NetUtil {

    private static final Logger logger = LoggerFactory.getLogger(NetUtil.class);
    private static final Logger errorLogger = LoggerFactory.getLogger("error");

    private static CloseableHttpClient httpClient = null;

    private static synchronized CloseableHttpClient getHttpClient() {

        if (httpClient == null) {

            ConnectionKeepAliveStrategy myStrategy = (response, context) -> {
                HeaderElementIterator it = new BasicHeaderElementIterator
                        (response.headerIterator(HTTP.CONN_KEEP_ALIVE));
                while (it.hasNext()) {
                    HeaderElement he = it.nextElement();
                    String param = he.getName();
                    String value = he.getValue();
                    if (value != null && "timeout".equalsIgnoreCase(param)) {
                        return Long.parseLong(value) * 1000;
                    }
                }
                return 10 * 1000;//如果没有约定，则默认定义时长为60s
            };


            //注册访问协议相关的Socket工厂
            Registry<ConnectionSocketFactory> socketFactoryRegistry = RegistryBuilder.<ConnectionSocketFactory>create()
                    .register("http", PlainConnectionSocketFactory.INSTANCE)
                    .register("https", SSLConnectionSocketFactory.getSystemSocketFactory())
                    .build();

            //HttpConnection 工厂:配置写请求/解析响应处理器
            HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> connectionFactory
                    = new ManagedHttpClientConnectionFactory(DefaultHttpRequestWriterFactory.INSTANCE,
                    DefaultHttpResponseParserFactory.INSTANCE);

            //DNS 解析器
            DnsResolver dnsResolver = SystemDefaultDnsResolver.INSTANCE;

            //创建池化连接管理器
            PoolingHttpClientConnectionManager manager = new PoolingHttpClientConnectionManager(socketFactoryRegistry, connectionFactory, dnsResolver);

            //默认为Socket配置
            SocketConfig defaultSocketConfig = SocketConfig.custom().setTcpNoDelay(true).build();
            manager.setDefaultSocketConfig(defaultSocketConfig);

            manager.setMaxTotal(4000); //设置整个连接池的最大连接数
            //每个路由的默认最大连接，每个路由实际最大连接数由DefaultMaxPerRoute控制，而MaxTotal是整个池子的最大数
            //设置过小无法支持大并发(ConnectionPoolTimeoutException) Timeout waiting for connection from pool
            manager.setDefaultMaxPerRoute(1000);//每个路由的最大连接数，默认为2
            //在从连接池获取连接时，连接不活跃多长时间后需要进行一次验证，默认为2s
            manager.setValidateAfterInactivity(5 * 1000);

            //默认请求配置

            RequestConfig defaultRequestConfig = RequestConfig.custom()
                    .setConnectTimeout(100) //设置连接超时时间，2s
                    .setSocketTimeout(500) //设置等待数据超时时间，5s
                    .setConnectionRequestTimeout(10) //设置从连接池获取连接的等待超时时间
                    .setCookieSpec(CookieSpecs.STANDARD)
                    .build();

            //创建HttpClient
            httpClient = HttpClients.custom()
                    .setConnectionManager(manager)
                    .setConnectionManagerShared(false) //连接池不是共享模式
                    .evictIdleConnections(60, TimeUnit.SECONDS) //定期回收空闲连接
                    .evictExpiredConnections()// 定期回收过期连接
                    .setConnectionTimeToLive(10, TimeUnit.SECONDS) //连接存活时间，如果不设置，则根据长连接信息决定
                    .setDefaultRequestConfig(defaultRequestConfig) //设置默认请求配置
                    .setConnectionReuseStrategy(DefaultConnectionReuseStrategy.INSTANCE) //连接重用策略，即是否能keepAlive
                    .setKeepAliveStrategy(myStrategy) //长连接配置，即获取长连接生产多长时间
                    .setRetryHandler(new DefaultHttpRequestRetryHandler(0, false)) //设置重试次数，默认是3次，当前是禁用掉（根据需要开启）
                    .build();


            //JVM 停止或重启时，关闭连接池释放掉连接(跟数据库连接池类似)
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                try {
                    if (httpClient != null) {
                        httpClient.close();
                    }
                } catch (IOException e) {
                    logger.error("error when close httpClient:{}", e.getMessage(), e);
                }
            }));
        }
        return httpClient;
    }

    /**
     * 将json打印成get请求，用于排查get请求问题
     *
     * @param jsonParams String
     * @param baseUrl    String
     * @return String
     */
    public static String jsonToGet(String jsonParams, String baseUrl) {
        // 解析 JSON 字符串为 JSON 对象
        Gson gson = new Gson();
        JsonObject jsonObject = gson.fromJson(jsonParams, JsonObject.class);

        // 将 JSON 对象转化为查询字符串
        String queryString = "";
        try {
            StringBuilder stringBuilder = new StringBuilder();
            for (String key : jsonObject.keySet()) {
                String value = URLEncoder.encode(jsonObject.get(key).getAsString(), "UTF-8");
                stringBuilder.append(key).append("=").append(value).append("&");
            }
            queryString = stringBuilder.toString();
            queryString = queryString.substring(0, queryString.length() - 1); // 去除末尾的 "&"
        } catch (UnsupportedEncodingException e) {
            errorLogger.info("mifu jsonToGet 异常：{}", e.getMessage());
        }

        return baseUrl + "?" + queryString;
    }

    /**
     * Post 请求
     *
     * @param url       目标地址
     * @param parameter 参数
     * @return 响应数据
     */
    public static String httpPost(String dspName, String url, Object parameter, Map<String, String> headers, String failureCode) {
        long startTime = System.currentTimeMillis();
        int statusCode = 0;
        long endTime = 0;
        String body = failureCode;
        boolean isSuccess = true;

        CloseableHttpResponse response = null;
        try {
            HttpPost post = new HttpPost(url);
            if (parameter instanceof String) {
                post.setEntity(new StringEntity((String) parameter, "utf-8"));
            } else if (!ObjectUtils.isEmpty(parameter)) {
                String parameterJson = JSON.toJSONString(parameter);
                post.setEntity(new StringEntity(parameterJson, "utf-8"));
            }
            packageHeader(headers, post);
            response = getHttpClient().execute(post);
            endTime = System.currentTimeMillis() - startTime;
            if (endTime > 200) {
                logger.info("调用API 花费时间(单位：毫秒)：{},url:{}", endTime, url.substring(0, 20));
            }
            statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200 && statusCode != 204 && statusCode != 400) {
                if (statusCode >= 500 || statusCode <= 300) {
                    isSuccess = false;
                    errorLogger.error("POST 请求调用失败:code:{},url:{},param:{}", statusCode, url, JSON.toJSONString(parameter));
                }
            } else {
                if (response.getEntity() != null) {
                    body = EntityUtils.toString(response.getEntity(), Consts.UTF_8);
                }
            }
        } catch (ConnectTimeoutException timeoutException) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("POST 连接超时异常：url:{}", url);
        } catch (SocketTimeoutException timeoutException) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("POST 套接字超时异常：url:{}", url);
        } catch (Exception e) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("POST 请求异常调用失败2：url:{},param:{},message:{}", url, JSON.toJSONString(parameter), e.getMessage());
        } finally {
            if (response != null) {
                EntityUtils.consumeQuietly(response.getEntity());
            }
        }
        //如果dspName是空的话则不是正常的请求dsp有可能是上报
        if (StringUtils.hasText(dspName)) {
            //状态码返回 0 则代表未知
            MonitorUtil.monitorDspCodeTime(dspName, statusCode, (int) (System.currentTimeMillis() - startTime));
            //判断本次请求是否成功，成功则为 true，失败则为 false
            MonitorUtil.monitorDspReqSuccessOrFail(dspName, isSuccess);
        }
        return body;
    }

    public static String postWithParamsForString(String dspName, String url, List<NameValuePair> params) {
        int statusCode = 0;
        boolean isSuccess = true;
        long startTime = System.currentTimeMillis();
        String body = "";

        CloseableHttpResponse response = null;
        try {
            HttpPost post = new HttpPost(url);
            post.setEntity(new UrlEncodedFormEntity(params, "UTF-8"));
            post.setHeader("Content-type", "application/x-www-form-urlencoded");
            response = getHttpClient().execute(post);
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 200) {
                logger.info("调用API 花费时间(单位：毫秒)：{},url:{}", endTime, url.substring(0, 20));
            }
            statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200 && statusCode != 204) {
                errorLogger.error("POST 请求调用失败:code:{},url:{},param:{}", statusCode, url, JSON.toJSONString(params));
            } else {
                body = EntityUtils.toString(response.getEntity(), Consts.UTF_8);
            }
        } catch (ConnectTimeoutException timeoutException) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("POST 连接超时异常：url:{}", url);
        } catch (SocketTimeoutException timeoutException) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("POST 套接字超时异常：url:{}", url);
        } catch (Exception e) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("POST 请求异常调用失败2：url:{},param:{},message:{}", url, JSON.toJSONString(params), e.getMessage());
        } finally {
            if (response != null) {
                EntityUtils.consumeQuietly(response.getEntity());
            }
        }
        //如果dspName是空的 请求则不是预算请求 可能是上报请求
        if (StringUtils.hasText(dspName)) {
            //状态码返回 0 则代表未知
            MonitorUtil.monitorDspCodeTime(dspName, statusCode, (int) (System.currentTimeMillis() - startTime));
            //判断本次请求是否成功，成功则为 true，失败则为 false
            MonitorUtil.monitorDspReqSuccessOrFail(dspName, isSuccess);
        }
        return body;
    }

    public static String postWithParamsForString(String dspName, String url, Map<String, String> header, List<NameValuePair> params) {
        int statusCode = 0;
        boolean isSuccess = true;
        long startTime = System.currentTimeMillis();
        String body = "";

        CloseableHttpResponse response = null;
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpPost post = new HttpPost(url);
            post.setEntity(new UrlEncodedFormEntity(params));
            post.setHeader("Content-type", "application/x-www-form-urlencoded");
            header.forEach(post::addHeader);
            response = httpClient.execute(post);
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 200) {
                System.out.println("调用API 花费时间(单位：毫秒)： " + endTime + ", url: " + url.substring(0, 20));
            }
            statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200 && statusCode != 204) {
                System.err.println("POST 请求调用失败: code: " + statusCode + ", url: " + url + ", param: " + params.toString());
            } else {
                body = EntityUtils.toString(response.getEntity(), Consts.UTF_8);
            }
        } catch (ConnectTimeoutException timeoutException) {
            statusCode = 0;
            isSuccess = false;
            System.err.println("POST 连接超时异常: url: " + url);
        } catch (SocketTimeoutException timeoutException) {
            statusCode = 0;
            isSuccess = false;
            System.err.println("POST 套接字超时异常: url: " + url);
        } catch (Exception e) {
            statusCode = 0;
            isSuccess = false;
            System.err.println("POST 请求异常调用失败: url: " + url + ", param: " + params.toString() + ", message: " + e.getMessage());
        } finally {
            if (response != null) {
                EntityUtils.consumeQuietly(response.getEntity());
            }
        }

        // 如果 dspName 是空的，请求则不是预算请求，可能是上报请求
        if (dspName != null && !dspName.isEmpty()) {
            // 状态码返回 0 则代表未知
            MonitorUtil.monitorDspCodeTime(dspName, statusCode, (int) (System.currentTimeMillis() - startTime));
            // 判断本次请求是否成功，成功则为 true，失败则为 false
            MonitorUtil.monitorDspReqSuccessOrFail(dspName, isSuccess);
        }
        return body;
    }

    public static String httpPost(String url, Object parameter) {
        return httpPost(null, url, parameter, null, null);
    }

    public static String httpPost(String dspName, String url, Object parameter) {
        return httpPost(dspName, url, parameter, null, null);
    }

    public static String httpPost(String dspName, String url, Object parameter, Map<String, String> headers) {
        return httpPost(dspName, url, parameter, headers, null);
    }

    public static String httpPost(String url, Object parameter, Map<String, String> headers) {
        return httpPost(null, url, parameter, headers, null);
    }


    public static String httpGet(String url, Map<String, Object> parameter) {
        return httpGet(null, url, parameter, null, null);
    }

    public static String httpGet(String url, Map<String, Object> parameter, Map<String, Object> requestHeader) {
        return httpGet(null, url, parameter, requestHeader, null);
    }

    public static String httpGet(String dspName, String url, Map<String, Object> parameter) {
        return httpGet(dspName, url, parameter, null, null);
    }

    public static String httpGet(String dspName, String url, Map<String, Object> parameter, Map<String, Object> requestHeader) {
        return httpGet(dspName, url, parameter, requestHeader, null);
    }

    /**
     * Get 请求
     *
     * @param url       目标地址
     * @param parameter 参数
     * @return 响应数据
     */
    public static String httpGet(String dspName, String url, Map<String, Object> parameter, Map<String, Object> header, String failureCode) {
        int statusCode = 0;
        long endTime = 0;
        String body = failureCode;
        boolean isSuccess = true;
        CloseableHttpResponse response = null;
        long startTime = System.currentTimeMillis();
        try {
            List<NameValuePair> value = new ArrayList<>();

            if (!CollectionUtils.isEmpty(parameter)) {
                for (Map.Entry<?, ?> o : parameter.entrySet()) {
                    if (!ObjectUtils.isEmpty(o.getValue())) {
                        value.add(new BasicNameValuePair(o.getKey().toString(), o.getValue().toString()));
                    }
                }
                if (parameter.get("hz_id") != null && !"".equals(parameter.get("hz_id"))) {
                    url = url + "&" + URLEncodedUtils.format(value, StandardCharsets.UTF_8);
                } else {
                    url = url + "?" + URLEncodedUtils.format(value, StandardCharsets.UTF_8);
                }
            }

            HttpGet get = new HttpGet(url);
            setGetHeader(get, header);
            response = getHttpClient().execute(get);
            endTime = System.currentTimeMillis() - startTime;
            if (endTime > 200) {
                logger.info("调用API 花费时间(单位：毫秒)：{},url:{}", endTime, url.substring(0, 20));
            }
            statusCode = response.getStatusLine().getStatusCode();
            if (response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                HttpEntity entity = response.getEntity();
                body = EntityUtils.toString(entity, StandardCharsets.UTF_8);
            } else if (response.getStatusLine().getStatusCode() == HttpStatus.SC_NO_CONTENT) {
                body = "";
            } else {
                errorLogger.error("GET 请求调用失败:code:{},url:{},param:{}",
                        response.getStatusLine().getStatusCode(), url, JSON.toJSONString(parameter));
                isSuccess = false;
            }
        } catch (ConnectTimeoutException timeoutException) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("GET 连接超时异常：url:{},param:{},message:{}", url, JSON.toJSONString(parameter), timeoutException.getMessage());
        } catch (SocketTimeoutException timeoutException) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("GET 套接字超时异常：url:{}", url);
        } catch (Exception e) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("GET 请求异常调用失败：url:{},param:{},message:{}", url, JSON.toJSONString(parameter), e.getMessage());
        } finally {
            if (response != null) {
                EntityUtils.consumeQuietly(response.getEntity());
            }
        }
        //如果dspName是空的 请求则不是预算请求 可能是上报请求
        if (StringUtils.hasText(dspName)) {
            //状态码返回 0 则代表未知
            MonitorUtil.monitorDspCodeTime(dspName, statusCode, (int) (System.currentTimeMillis() - startTime));
            //判断本次请求是否成功，成功则为 true，失败则为 false
            MonitorUtil.monitorDspReqSuccessOrFail(dspName, isSuccess);
        }
        return body;
    }

    public static byte[] protobuf(String dspName, String url, ByteArrayEntity reqBody) {
        int statusCode = 0;
        boolean isSuccess = true;
        byte[] body = null;
        long startTime = System.currentTimeMillis();
        CloseableHttpResponse response = null;
        try {
            HttpPost post = new HttpPost(url);
            post.setEntity(reqBody);
            post.setHeader("Content-Type", "application/octet-stream");
            post.setHeader("Connection", "Keep-Alive");
            response = getHttpClient().execute(post);
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 200) {
                logger.info("调用API 花费时间(单位：毫秒)：{},url:{}", endTime, url.substring(0, 20));
            }
            statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200 && statusCode != 204) {
                errorLogger.error("POST 请求调用失败:code:{},url:{},param:{}", statusCode, url, "");
                isSuccess = false;
            } else {
                if (response.getEntity() != null) {
                    body = EntityUtils.toByteArray(response.getEntity());
                }
            }
        } catch (ConnectTimeoutException timeoutException) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("POST 连接超时异常：url:{}", url);
        } catch (SocketTimeoutException timeoutException) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("POST 套接字超时异常：url:{}", url);
        } catch (Exception e) {
            errorLogger.error("POST 请求异常调用失败2：url:{},param:{},message:{}", url, "", e.getMessage());
            statusCode = 0;
            isSuccess = false;
        } finally {
            if (response != null) {
                EntityUtils.consumeQuietly(response.getEntity());
            }
        }
        //如果dspName是空的 请求则不是预算请求 可能是上报请求
        if (StringUtils.hasText(dspName)) {
            //状态码返回 0 则代表未知
            MonitorUtil.monitorDspCodeTime(dspName, statusCode, (int) (System.currentTimeMillis() - startTime));
            //判断本次请求是否成功，成功则为 true，失败则为 false
            MonitorUtil.monitorDspReqSuccessOrFail(dspName, isSuccess);
        }
        return body;
    }

    public static byte[] protobuf(String dspName, String url, ByteArrayEntity reqBody, Map<String, String> header) {
        int statusCode = 0;
        boolean isSuccess = true;
        byte[] body = null;
        long startTime = System.currentTimeMillis();
        CloseableHttpResponse response = null;
        try {
            HttpPost post = new HttpPost(url);
            post.setEntity(reqBody);
            header.forEach(post::setHeader);
            response = getHttpClient().execute(post);
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 200) {
                logger.info("调用API 花费时间(单位：毫秒)：{},url:{}", endTime, url.substring(0, 20));
            }
            statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200 && statusCode != 204) {
                errorLogger.error("POST 请求调用失败:code:{},url:{},param:{}", statusCode, url, "");
                isSuccess = false;
            } else {
                if (response.getEntity() != null) {
                    body = EntityUtils.toByteArray(response.getEntity());
                }
            }
        } catch (ConnectTimeoutException timeoutException) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("POST 连接超时异常：url:{}", url);
        } catch (SocketTimeoutException timeoutException) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("POST 套接字超时异常：url:{}", url);
        } catch (Exception e) {
            errorLogger.error("POST 请求异常调用失败2：url:{},param:{},message:{}", url, "", e.getMessage());
            statusCode = 0;
            isSuccess = false;
        } finally {
            if (response != null) {
                EntityUtils.consumeQuietly(response.getEntity());
            }
        }
        //如果dspName是空的 请求则不是预算请求 可能是上报请求
        if (StringUtils.hasText(dspName)) {
            //状态码返回 0 则代表未知
            MonitorUtil.monitorDspCodeTime(dspName, statusCode, (int) (System.currentTimeMillis() - startTime));
            //判断本次请求是否成功，成功则为 true，失败则为 false
            MonitorUtil.monitorDspReqSuccessOrFail(dspName, isSuccess);
        }
        return body;
    }

    public static byte[] rewriteProtobuf(String dspName, String url, ByteArrayEntity reqBody, String contentTypeValue, String tokenName, String tokenValue) {
        int statusCode = 0;
        boolean isSuccess = true;
        byte[] body = null;
        long startTime = System.currentTimeMillis();
        CloseableHttpResponse response = null;
        try {
            HttpPost post = new HttpPost(url);
            post.setEntity(reqBody);
            post.setHeader("Content-Type", contentTypeValue);
            if (StringUtils.hasText(tokenName) && StringUtils.hasText(tokenValue)) {
                post.setHeader(tokenName, tokenValue);
            }
            response = getHttpClient().execute(post);
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 200) {
                logger.info("调用API 花费时间(单位：毫秒)：{},url:{}", endTime, url.substring(0, 20));
            }
            statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200 && statusCode != 204) {
                errorLogger.error("POST 请求调用失败:code:{},url:{},param:{}", statusCode, url, "");
            } else {
                if (response.getEntity() != null) {
                    body = EntityUtils.toByteArray(response.getEntity());
                }
            }
        } catch (ConnectTimeoutException timeoutException) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("POST 连接超时异常：url:{}", url);
        } catch (SocketTimeoutException timeoutException) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("POST 套接字超时异常：url:{}", url);
        } catch (Exception e) {
            statusCode = 0;
            isSuccess = false;
            errorLogger.error("POST 请求异常调用失败2：url:{},param:{},message:{}", url, "", e.getMessage());
        } finally {
            if (response != null) {
                EntityUtils.consumeQuietly(response.getEntity());
            }
        }
        //如果dspName是空的 请求则不是预算请求 可能是上报请求
        if (StringUtils.hasText(dspName)) {
            //状态码返回 0 则代表未知
            MonitorUtil.monitorDspCodeTime(dspName, statusCode, (int) (System.currentTimeMillis() - startTime));
            //判断本次请求是否成功，成功则为 true，失败则为 false
            MonitorUtil.monitorDspReqSuccessOrFail(dspName, isSuccess);
        }
        return body;
    }

    /**
     * 设置请求头
     *
     * @param httpRequestBase HttpRequestBase
     */
    private static void setHeader(HttpRequestBase httpRequestBase, String ua) {
        httpRequestBase.setHeader("Accept", "application/json");
        httpRequestBase.addHeader("Content-type", "application/json;charset=utf-8");
        if (!StringUtils.isEmpty(ua)) {
            httpRequestBase.addHeader("User-Agent", ua);
        }
    }

    /**
     * 设置请求头
     *
     * @param httpRequestBase HttpRequestBase
     */
    private static void setGetHeader(HttpRequestBase httpRequestBase, Map<String, Object> header) {
        if (!CollectionUtils.isEmpty(header)) {
            header.forEach((name, val) -> httpRequestBase.addHeader(name, val.toString()));
        }
    }


    public static void packageHeader(Map<String, String> params, HttpRequestBase httpMethod) {
        // 封装请求头
        if (params != null) {
            for (Map.Entry<String, String> entry : params.entrySet()) {
                // 设置到请求头到HttpRequestBase对象中
                httpMethod.setHeader(entry.getKey(), entry.getValue());
            }
        }
    }


}
