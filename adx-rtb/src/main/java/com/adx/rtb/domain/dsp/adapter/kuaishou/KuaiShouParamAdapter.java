package com.adx.rtb.domain.dsp.adapter.kuaishou;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.bid.model.Impression;
import com.adx.rtb.domain.dsp.adapter.ParamAdapter;
import com.adx.rtb.domain.slot.model.BiddingSlot;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 快手参数适配器
 * 迁移自旧代码的 KuaiShouParamAdapter
 */
@Slf4j
@Component
public class KuaiShouParamAdapter {

    public KuaiShouRequest convertRequest(FullBidRequest bidRequest, BiddingSlot slot) {
        if (bidRequest.getImp() == null || bidRequest.getImp().isEmpty()) {
            return null;
        }

        Impression imp = bidRequest.getImp().get(0);
        
        // 计算出价
        int bidDspPrice = 0;
        if (slot.getDspSettlementType() != null && slot.getDspSettlementType() == 2) {
            if (imp.getBidfloor() == null || imp.getBidfloor().compareTo(BigDecimal.ZERO) == 0) {
                return null; // 没带价格不请求
            }
            bidDspPrice = imp.getBidfloor().intValue() + (imp.getRofit() != null ? imp.getRofit() : 0);
        }

        KuaiShouRequest request = new KuaiShouRequest();
        request.setProtocolVersion("1.1.15");
        
        // 设置应用信息
        if (bidRequest.getApp() != null) {
            KuaiShouAppInfo appInfo = new KuaiShouAppInfo();
            appInfo.setName(bidRequest.getApp().getName());
            appInfo.setPackageName(bidRequest.getApp().getBundle());
            appInfo.setVersion(bidRequest.getApp().getVer());
            request.setAppInfo(appInfo);
        }
        
        // 设置广告位信息
        KuaiShouImpInfo impInfo = new KuaiShouImpInfo();
        impInfo.setPosId(Long.parseLong(slot.getDspSlotCode() != null ? slot.getDspSlotCode() : "0"));
        impInfo.setAdNum(1);
        impInfo.setCpmBidFloor(bidDspPrice);
        if (imp.getW() != null) {
            impInfo.setWidth(imp.getW());
        }
        if (imp.getH() != null) {
            impInfo.setHeight(imp.getH());
        }
        request.setImpInfo(List.of(impInfo));
        
        // 设置设备信息
        if (bidRequest.getDevice() != null) {
            KuaiShouDeviceInfo deviceInfo = new KuaiShouDeviceInfo();
            deviceInfo.setImei(bidRequest.getDevice().getDid());
            deviceInfo.setImeiMd5(bidRequest.getDevice().getDidmd5());
            deviceInfo.setOsType(getOsType(bidRequest.getDevice().getOs()));
            deviceInfo.setOsVersion(bidRequest.getDevice().getOsv());
            deviceInfo.setScreenWidth(bidRequest.getDevice().getW());
            deviceInfo.setScreenHeight(bidRequest.getDevice().getH());
            deviceInfo.setDeviceModel(bidRequest.getDevice().getModel());
            deviceInfo.setDeviceBrand(bidRequest.getDevice().getMake());
            request.setDeviceInfo(deviceInfo);
        }
        
        // 设置网络信息
        if (bidRequest.getDevice() != null) {
            KuaiShouNetworkInfo networkInfo = new KuaiShouNetworkInfo();
            networkInfo.setIp(bidRequest.getDevice().getIp());
            request.setNetworkInfo(networkInfo);
        }
        
        request.setBidfloor(imp.getBidfloor() != null ? imp.getBidfloor().intValue() : 0);
        request.setRofit(imp.getRofit());
        request.setImpid(imp.getId());
        request.setTagid(imp.getTagid());
        
        return request;
    }

    public FullBidResponse convertResponse(
        KuaiShouRequest request,
        KuaiShouResponse response,
        FullBidRequest bidRequest,
        BiddingSlot slot
    ) {
        if (response == null || response.getImpAdInfo() == null || response.getImpAdInfo().isEmpty()) {
            return null;
        }
        
        KuaiShouAdInfo adInfo = response.getImpAdInfo().get(0).getAdInfo();
        if (adInfo == null || adInfo.getAdBaseInfo() == null || 
            !StringUtils.hasText(adInfo.getAdBaseInfo().getShowUrl())) {
            return null;
        }
        
        FullBidResponse bidResponse = FullBidResponse.builder()
            .id(bidRequest.getId())
            .bidid(generateBidId())
            .impid(request.getImpid())
            .tagid(request.getTagid())
            .bidPrice(BigDecimal.valueOf(request.getBidfloor() != null ? request.getBidfloor() : 0))
            .basePrice(BigDecimal.valueOf(adInfo.getAdBaseInfo().getEcpm() != null ? adInfo.getAdBaseInfo().getEcpm() : 0))
            .build();
        
        // 设置创意信息
        if (adInfo.getAdBaseInfo() != null) {
            // TODO: 设置创意URL、图片等
            bidResponse.setNurl(adInfo.getAdBaseInfo().getShowUrl());
        }
        
        return bidResponse;
    }

    private String getOsType(String os) {
        if (os == null) {
            return "UNKNOWN";
        }
        String osLower = os.toLowerCase();
        if (osLower.contains("android")) {
            return "ANDROID";
        } else if (osLower.contains("ios")) {
            return "IOS";
        }
        return "UNKNOWN";
    }

    private String generateBidId() {
        return System.currentTimeMillis() + "_" + (int)(Math.random() * 10000);
    }

    // 快手请求/响应数据结构（简化版）
    @Data
    public static class KuaiShouRequest {
        private String protocolVersion;
        private KuaiShouAppInfo appInfo;
        private List<KuaiShouImpInfo> impInfo;
        private KuaiShouDeviceInfo deviceInfo;
        private KuaiShouNetworkInfo networkInfo;
        private Integer bidfloor;
        private Integer rofit;
        private String impid;
        private String tagid;
    }

    @Data
    public static class KuaiShouAppInfo {
        private String name;
        @JsonProperty("packageName")
        private String packageName;
        private String version;
    }

    @Data
    public static class KuaiShouImpInfo {
        private Long posId;
        private Integer adNum;
        private Integer cpmBidFloor;
        private Integer width;
        private Integer height;
    }

    @Data
    public static class KuaiShouDeviceInfo {
        private String imei;
        private String imeiMd5;
        private String osType;
        private String osVersion;
        private Integer screenWidth;
        private Integer screenHeight;
        private String deviceModel;
        private String deviceBrand;
    }

    @Data
    public static class KuaiShouNetworkInfo {
        private String ip;
    }

    @Data
    public static class KuaiShouResponse {
        private Long result;
        private Long llsid;
        private String errorMsg;
        private List<KuaiShouImpAdInfo> impAdInfo;
    }

    @Data
    public static class KuaiShouImpAdInfo {
        private KuaiShouAdInfo adInfo;
    }

    @Data
    public static class KuaiShouAdInfo {
        private KuaiShouAdBaseInfo adBaseInfo;
    }

    @Data
    public static class KuaiShouAdBaseInfo {
        private String showUrl;
        private Integer ecpm;
    }
}

