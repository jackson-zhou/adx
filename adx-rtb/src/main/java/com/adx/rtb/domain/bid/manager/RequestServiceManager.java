package com.adx.rtb.domain.bid.manager;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.slot.model.BiddingSlot;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;

/**
 * DSP 请求管理
 * 迁移自旧代码的 RequestServiceManager
 */
@Slf4j
@Component
public class RequestServiceManager {

    private static final ExecutorService executors = new ThreadPoolExecutor(
        1200, 1200,
        30L, TimeUnit.SECONDS,
        new LinkedBlockingQueue<>(100),
        new ThreadPoolExecutor.CallerRunsPolicy()
    );

    private static final long DEFAULT_TIMEOUT_MS = 300; // 默认超时时间 300ms

    /**
     * 异步竞价
     */
    public CompletableFuture<List<FullBidResponse>> bidding(FullBidRequest request, BiddingSlot slot) {
        Map<String, String> context = MDC.getCopyOfContextMap();
        RequestServiceManager instance = this;
        return CompletableFuture.supplyAsync(() -> {
            if (slot.getRouteAddressList() != null && !slot.getRouteAddressList().isEmpty()) {
                return instance.forwardBidding(context, request, slot);
            } else {
                return instance.normalBidding(context, request, slot);
            }
        }, executors);
    }

    /**
     * 转发路由竞价
     */
    private List<FullBidResponse> forwardBidding(
        Map<String, String> context,
        FullBidRequest request,
        BiddingSlot slot
    ) {
        // TODO: 实现转发路由逻辑
        MDC.setContextMap(context);
        try {
            // 转发到指定的服务请求
            return new ArrayList<>();
        } catch (Exception e) {
            log.error("转发竞价失败", e);
            return new ArrayList<>();
        } finally {
            MDC.clear();
        }
    }

    private final com.adx.rtb.domain.dsp.adapter.DspAdapterRegistry adapterRegistry;

    public RequestServiceManager(com.adx.rtb.domain.dsp.adapter.DspAdapterRegistry adapterRegistry) {
        this.adapterRegistry = adapterRegistry;
    }

    /**
     * 正常业务逻辑竞价
     */
    public List<FullBidResponse> normalBidding(
        Map<String, String> context,
        FullBidRequest request,
        BiddingSlot slot
    ) {
        MDC.setContextMap(context);
        try {
            com.adx.rtb.domain.dsp.adapter.RequestService service = adapterRegistry.getAdapter(slot.getDspId());
            if (service != null) {
                if (slot.getAppBundle() != null && !slot.getAppBundle().isEmpty()) {
                    com.adx.rtb.domain.bid.model.App app = com.adx.rtb.domain.bid.model.App.builder()
                        .bundle(slot.getAppBundle())
                        .name(slot.getAppName())
                        .ver(getAppVersion(request.getDevice(), slot))
                        .build();
                    request.setApp(app);
                }
                List<FullBidResponse> datas = service.bidding(request, slot);
                if (datas != null && !datas.isEmpty()) {
                    datas.forEach(item -> {
                        item.setIsDividedInto(request.getIsDividedinto());
                        item.setIsFixedPrice(request.getIsFixedPrice());
                        item.setDealid(request.getDealid());
                        item.setDauConfId(request.getDauConfigId());
                    });
                }
                return datas;
            }
            return new ArrayList<>();
        } catch (Exception e) {
            log.error("正常竞价失败", e);
            return new ArrayList<>();
        } finally {
            MDC.clear();
        }
    }

    private String getAppVersion(com.adx.rtb.domain.bid.model.Device device, BiddingSlot slot) {
        if (slot.getAppVers() != null && !slot.getAppVers().isEmpty() && device != null) {
            // 使用设备ID来计算版本
            String deviceId = device.getDid() != null ? device.getDid() : "default";
            return slot.getAppVers().get((deviceId.hashCode() & Integer.MAX_VALUE) % slot.getAppVers().size());
        }
        return slot.getAppVer();
    }

    /**
     * 合并异步结果
     */
    public static <T> List<T> combineAsyncResult(Map<String, CompletableFuture<List<T>>> futures) {
        List<T> dataList = new ArrayList<>();
        if (futures != null && !futures.isEmpty()) {
            for (Map.Entry<String, CompletableFuture<List<T>>> item : futures.entrySet()) {
                try {
                    List<T> result = item.getValue().get(DEFAULT_TIMEOUT_MS, TimeUnit.MILLISECONDS);
                    if (result != null && !result.isEmpty()) {
                        dataList.addAll(result);
                    } else {
                        log.info("channel return null：key:{}", item.getKey());
                    }
                } catch (InterruptedException | ExecutionException | TimeoutException e) {
                    log.info("timeout: " + item.getKey());
                }
            }
        }
        return dataList;
    }

    /**
     * 通知 DSP 获胜
     */
    public static void notifyNurl(String nurl) {
        if (nurl != null && !nurl.isEmpty()) {
            executors.execute(() -> {
                try {
                    com.adx.rtb.util.NetUtil.httpGet("notify", nurl, null, null);
                } catch (Exception e) {
                    log.error("通知NURL失败: {}", nurl, e);
                }
            });
        }
    }

    /**
     * 通知上报（带请求头）
     */
    public static void notifyReport(String url, Map<String, Object> headers) {
        if (url != null && !url.isEmpty()) {
            executors.execute(() -> {
                try {
                    Map<String, Object> headerMap = new java.util.HashMap<>();
                    if (headers != null) {
                        headerMap.putAll(headers);
                    }
                    com.adx.rtb.util.NetUtil.httpGet("report", url, null, headerMap);
                } catch (Exception e) {
                    log.error("通知上报失败: {}", url, e);
                }
            });
        }
    }

    /**
     * 通知多个 URL
     */
    public static void notifyNurls(List<String> nurls) {
        if (nurls != null && !nurls.isEmpty()) {
            nurls.forEach(RequestServiceManager::notifyNurl);
        }
    }

    /**
     * 加密价格
     */
    public String cryptoPrice(FullBidResponse bidResponse, BiddingSlot slot) {
        com.adx.rtb.domain.dsp.adapter.RequestService service = adapterRegistry.getAdapter(slot.getDspId());
        if (service != null) {
            return service.cryptoPrice(bidResponse, slot);
        }
        return null;
    }

    /**
     * 失败报告
     */
    public void lossReport(FullBidResponse bidResponse, BiddingSlot slot) {
        com.adx.rtb.domain.dsp.adapter.RequestService service = adapterRegistry.getAdapter(slot.getDspId());
        if (service != null) {
            service.lossReport(bidResponse, slot);
        }
    }
}

