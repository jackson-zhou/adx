package com.dezhong.adx.rtb.controller;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.LogData;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.constant.SystemConstants;
import com.dezhong.adx.rtb.controller.req.ReportReq;
import com.dezhong.adx.rtb.service.ReportService;
import com.dezhong.adx.rtb.util.StringUtil;
import org.apache.ibatis.annotations.Param;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import jakarta.annotation.Resource;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import static com.dezhong.adx.rtb.constant.RedisConstants.SLOT_HEADER_DATE;

/**
 * 广告投放监控
 *
 * @author by cjf on 2021/04/04.
 */
@RestController
@RequestMapping(value = {"report", "trk"})
public class ReportController {
    protected final Logger elog = LoggerFactory.getLogger("error");
    protected final Logger other = LoggerFactory.getLogger("other");
    protected final Logger log = LoggerFactory.getLogger(getClass());

    @Resource
    private ReportService reportService;
    @Resource
    private StringRedisTemplate redis;


    @GetMapping(value = {"event", "rep"}, produces = "application/json;charset=UTF-8")
    public String handleEvent(ReportReq reportReq, HttpServletRequest request, @RequestHeader Map<String, Object> headers) {
        try {
            reportService.handleEvent(reportReq, request, headers);
        } catch (Exception e) {
            elog.error("handleEvent error:{},param:{}", e.getMessage(), JSON.toJSONString(reportReq), e);
            return "{\"code\":1,\"msg\":\"error\"}";
        }
        return "{\"code\":0,\"msg\":\"sucess\"}";
    }

    @GetMapping(value = "report/callback", produces = "application/json;charset=UTF-8")
    public String callbackByDaHangHai(Object res) {
        log.info("dahanghai callback:{}", JSON.toJSONString(res));
        return "{\"code\":0,\"message\":\"sucess\",\"data\":\"\"}";
    }


    @GetMapping(value = "redirect")
    public RedirectView redirectLandingPage(@Param("url") String url, @Param("slot") String slot,@Param("u") String u,
                                            @RequestHeader Map<String, String> headers,HttpServletRequest request) {

        Cookie[] cookies = request.getCookies();
        log.info("redirectLandingPage url:{},slot:{},u:{}", url, slot,u);
        headers.remove("host");
        String headerJson = JSON.toJSONString(headers);
        if (StringUtils.hasText(headerJson)) {
            if (headerJson.contains(".com")
                    || headerJson.contains("com.")
                    || headerJson.contains("domain")
                    || headerJson.contains(".cn")
                    || headerJson.contains("cn.")) {
                other.info("redirect domain slotId:{},u:{},h:{}", slot,u,headerJson);
                redis.opsForHash().putIfAbsent(SLOT_HEADER_DATE, slot.split("[_]")[0], "落地页请求头携带包名\n" + headerJson);
                return null;
            }
        }
        if (cookies != null) {
            String cookie = JSON.toJSONString(cookies);
            if (cookie.contains(".com")
                    || cookie.contains("com.")
                    || cookie.contains("domain")
                    || cookie.contains(".cn")
                    || cookie.contains("cn.")) {
                other.info("redirect domain slotId:{},u:{},c:{}", slot,u,cookie);
                redis.opsForHash().putIfAbsent(SLOT_HEADER_DATE, slot.split("[_]")[0], "落地页请求头携带包名cookie\n" + cookie);
                return null;
            }
        }
        return new RedirectView(url);
    }


    @GetMapping(value = "data")
    public void supplementaryData(@RequestParam String key) {
        log.info("supplementaryData start");
        try {
            ExecutorService executors = new ThreadPoolExecutor(50, 50,
                    30L, TimeUnit.SECONDS, new LinkedBlockingQueue<>(1),
                    new ThreadPoolExecutor.CallerRunsPolicy());
            //BufferedReader是可以按行读取文件
            FileInputStream inputStream = new FileInputStream("/opt/logs/" + key + ".log");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            String str;
            while ((str = bufferedReader.readLine()) != null) {
                String finalStr = str;
                executors.execute(() -> {
                    ReportReq reportReq = JSON.parseObject(finalStr.substring(0, finalStr.indexOf(",header:")), ReportReq.class);
                    Map<String, Object> headers = JSON.parseObject(finalStr.substring(finalStr.indexOf(",header:") + 8)).getInnerMap();
                    try {
                        reportService.handleEvent(reportReq, null, headers);
                    } catch (Exception e) {
                        log.error("supplementaryData handleEvent:{},json:{}", e.getMessage(), finalStr, e);
                    }
                });
            }
            //close
            inputStream.close();
            bufferedReader.close();
        } catch (IOException e) {
            log.error("supplementaryData error:{}", e.getMessage(), e);
        }
        log.info("supplementaryData end");
    }

    @GetMapping(value = "data2")
    public void supplementaryData2(@RequestParam String key) {
        log.info("supplementaryData start");
        try {
            ExecutorService executors = new ThreadPoolExecutor(50, 50,
                    30L, TimeUnit.SECONDS, new LinkedBlockingQueue<>(1),
                    new ThreadPoolExecutor.CallerRunsPolicy());
            //BufferedReader是可以按行读取文件
            FileInputStream inputStream = new FileInputStream("/opt/logs/" + key + ".log");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            String str;
            while ((str = bufferedReader.readLine()) != null) {
                String finalStr = str;
                executors.execute(() -> {
                    List<LogData> datas = JSON.parseArray(finalStr.substring(finalStr.indexOf("data:") + 5), LogData.class);
                    reportService.addReport(datas);
                });
            }
            //close
            inputStream.close();
            bufferedReader.close();
        } catch (IOException e) {
            log.error("supplementaryData error:{}", e.getMessage(), e);
        }
        log.info("supplementaryData end");
    }


    @GetMapping(value = "data3")
    public void supplementaryData3(@RequestParam String key) {
        log.info("supplementaryData3 start");
        try {
            int current = 0;
            //BufferedReader是可以按行读取文件
            FileInputStream inputStream = new FileInputStream("/opt/logs/" + key);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            String str;
            while ((str = bufferedReader.readLine()) != null) {
                String[] finalStr = str.split(",");
                if(StringUtils.hasText(finalStr[0]) && StringUtils.hasText(finalStr[1])){
                    String uimd5 = DigestUtils.md5DigestAsHex(finalStr[0].getBytes(StandardCharsets.UTF_8));
                    String ikey = RedisConstants.USER_DEVICE_INFO_BUCKET +
                            StringUtil.hashModulo(uimd5, SystemConstants.USER_DEVICE_INFO_BUCKET);
                    redis.opsForHash().putIfAbsent(ikey, uimd5,finalStr[1]);
                }
                current++;
                if (current % 10000 == 0) {
                    log.info("supplementaryData3 imp key:{},current:{}", key, current);
                }
            }
            //close
            inputStream.close();
            bufferedReader.close();
        } catch (IOException e) {
            log.error("supplementaryData3 error:{}", e.getMessage(), e);
        }
        log.info("supplementaryData3 end");
    }

    public static void main2(String[] args) throws Exception {
        int count = 0;
        int filename = 0;
        Set<String> data = new HashSet<>();
        BufferedWriter bw = null;
        FileInputStream inputStream = new FileInputStream("D:\\BaiduNetdiskDownload\\人群 aqy\\res_0314_0316.csv");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        String str;
        while ((str = bufferedReader.readLine()) != null) {
            count++;
            if(count == 1){
                bw = new BufferedWriter(new FileWriter("D:\\BaiduNetdiskDownload\\人群 aqy\\"+filename+".txt"));
                continue;
            }
            if(count > 2){
                String[] split = str.split("\t");
                if(split.length < 5){
                    continue;
                }
                if(StringUtils.hasText(split[1]) && StringUtils.hasText(split[2])) {

                    if("00000000-0000-0000-0000-000000000000".equals(split[1]) ||
                            "0".equals(split[1]) ||
                            "00000000000000000000000000000000".equals(split[1]) ||
                            "0000000000000000000000000000000000000000000000000000000000000000".equals(split[1])
                    ){
                        continue;
                    }

                    bw.write(split[1]+","+split[2]);
                    bw.newLine();
                    if (count >= 5000000) {
                        bw.close();
                        filename++;
                        count = 0;
                    }
                }
            }
        }
        bw.close();
        //close
        inputStream.close();
        bufferedReader.close();
    }
}
