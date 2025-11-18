package com.dezhong.adx.rtb.manager;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.App;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Device;
import com.dezhong.adx.rtb.config.properties.BidConfig;
import com.dezhong.adx.rtb.constant.enums.SdDspEnum;
import com.dezhong.adx.rtb.controller.req.ForwardBiddingReq;
import com.dezhong.adx.rtb.util.ApplicationUtil;
import com.dezhong.adx.rtb.util.NetUtil;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.*;
import java.util.concurrent.*;

/**
 * DSP 设配请求
 *
 * @author by cjf on 2021/04/05.
 */
@Slf4j
public class RequestServiceManager {

    public static final ExecutorService executors = new ThreadPoolExecutor(1200, 1200,
            30L, TimeUnit.SECONDS, new LinkedBlockingQueue<>(100),
            new ThreadPoolExecutor.CallerRunsPolicy());

    private static final BidConfig bidConfig = ApplicationUtil.getBean(BidConfig.class);

    public static CompletableFuture<List<BidResponse>> bidding(BidRequest request, Slot slot) {
        Map<String, String> context = MDC.getCopyOfContextMap();
        return CompletableFuture.supplyAsync(() -> {
            if (CollectionUtil.isNotEmpty(slot.getRouteAddressList())) {
                return forwardBidding(context, request, slot);
            } else {
                return normalBidding(context, request, slot);
            }
        }, executors);
    }


    /**
     * 转发路由，如果用户有配置路由信息，则转发到指定的服务请求
     *
     * @param context 日志上下文
     * @param request BidRequest
     * @param slot    Slot
     * @return BidResponse
     */
    public static List<BidResponse> forwardBidding(Map<String, String> context, BidRequest request, Slot slot) {
        try {
            List<String> routes = slot.getRouteAddressList();
            Collections.shuffle(routes);
            String hostAddress = InetAddress.getLocalHost().getHostAddress();
            if (!hostAddress.equals(routes.get(0))) {
                ForwardBiddingReq req = ForwardBiddingReq.builder()
                        .request(request)
                        .slot(slot)
                        .build();
                Map<String, String> header = new HashMap<>();
                header.put("Content-Type", "application/json;charset=utf-8");
                header.put("Accept", "application/json;charset=utf-8");
                String content = NetUtil.httpPost(slot.getDspName(), "http://" + routes.get(0) + "/forward/bidding", req, header);
                if (StringUtils.hasText(content)) {
                    return JSON.parseArray(content, BidResponse.class);
                }
            } else {
                return normalBidding(context, request, slot);
            }
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    /**
     * 正常的业务逻辑竞价
     *
     * @param context 日志上下文
     * @param request BidRequest
     * @param slot    Slot
     * @return BidResponse
     */
    public static List<BidResponse> normalBidding(Map<String, String> context, BidRequest request, Slot slot) {
        RequestService service = getRequestService(slot);
        MDC.setContextMap(context);
        try {
            if (service != null) {
                if (StringUtils.hasText(slot.getAppBundle())) {
                    App app = App.builder()
                            .bundle(slot.getAppBundle())
                            .name(slot.getAppName())
                            .ver(getAppVersion(request.getDevice(), slot))
                            .build();
                    request.setApp(app);
                }
                List<BidResponse> datas = service.bidding(request, slot);
                if (CollectionUtil.isNotEmpty(datas)) {
                    datas.forEach(item -> {
                        item.setDividedInto(request.isDividedinto());
                        item.setFixedPrice(request.isFixedPrice());
                        item.setDealid(request.getDealid());
                        item.setDauConfId(request.getDauConfigId());
                    });
                }
                return datas;
            } else {
                return new ArrayList<>();
            }
        } catch (Exception e) {
            return new ArrayList<>();
        } finally {
            MDC.clear();
        }
    }

    public static <T> List<T> combineAsyncResult(Map<String, CompletableFuture<List<T>>> futures) {
        List<T> dataList = new ArrayList<>();
        if (!CollectionUtils.isEmpty(futures)) {
            for (Map.Entry<String, CompletableFuture<List<T>>> item : futures.entrySet()) {
                try {
                    List<T> result = item.getValue().get(bidConfig.getExecutor().getTimeout(), TimeUnit.MILLISECONDS);
                    if (CollectionUtils.isEmpty(result)) {
                        log.info("channel return null ：key:{}", item.getKey());
                    } else {
                        dataList.addAll(result);
                    }
                } catch (InterruptedException | ExecutionException | TimeoutException e) {
                    log.info("timeout: " + item.getKey());
                }
            }
        }
        return dataList;
    }

    /**
     * 通知dsp获胜
     *
     * @param nurl 上报地址
     */
    public static void notifyNurl(String nurl) {
        if (StringUtils.hasText(nurl)) {
            executors.execute(() -> NetUtil.httpGet(nurl, null));
        }
    }

    public static void notifyReport(String nurl, Map<String, Object> headers) {
        if (StringUtils.hasText(nurl)) {
            executors.execute(() -> NetUtil.httpGet(nurl, new HashMap<>(), headers));
        }
    }


    public static String cryptoPrice(BidResponse bidResponse, Slot slot) {
        RequestService service = getRequestService(slot);
        if (service != null) {
            return service.cryptoPrice(bidResponse, slot);
        } else {
            return null;
        }
    }

    public static void lossReport(BidResponse bidResponse, Slot slot) {
        RequestService service = getRequestService(slot);
        if (service != null) {
            service.lossReport(bidResponse, slot);
        }
    }

    public static RequestService getRequestService(Slot slot) {
        return SdDspEnum.match(slot.getDspId());
    }

    public static void notifyNurls(List<String> nurls) {
        if (CollectionUtil.isNotEmpty(nurls)) {
            nurls.forEach(RequestServiceManager::notifyNurl);
        }
    }

    private static String getAppVersion(Device device, Slot slot) {
        if (CollectionUtil.isNotEmpty(slot.getAppVers())) {
            return slot.getAppVers().get((device.getUserId().hashCode() & Integer.MAX_VALUE) % slot.getAppVers().size());
        }
        return slot.getAppVer();
    }
}
