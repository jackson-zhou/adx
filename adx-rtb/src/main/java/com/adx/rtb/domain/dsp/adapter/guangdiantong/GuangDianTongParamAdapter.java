package com.adx.rtb.domain.dsp.adapter.guangdiantong;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.bid.model.Impression;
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
 * 广点通参数适配器
 * 迁移自旧代码的 GuangDianTongParamAdapter
 */
@Slf4j
@Component
public class GuangDianTongParamAdapter {

    public GuangDianTongRequest convertRequest(FullBidRequest bidRequest, BiddingSlot slot) {
        if (bidRequest.getImp() == null || bidRequest.getImp().isEmpty()) {
            return null;
        }

        Impression imp = bidRequest.getImp().get(0);
        
        GuangDianTongRequest request = new GuangDianTongRequest();
        
        // 设置请求ID
        request.setRequestId(bidRequest.getId());
        
        // 设置广告位信息
        GuangDianTongPlacement placement = new GuangDianTongPlacement();
        placement.setPlacementId(slot.getDspSlotCode() != null ? slot.getDspSlotCode() : "");
        placement.setAdType(getAdType(slot.getSlotTypeId()));
        if (imp.getW() != null) {
            placement.setWidth(imp.getW());
        }
        if (imp.getH() != null) {
            placement.setHeight(imp.getH());
        }
        request.setPlacement(placement);
        
        // 设置设备信息
        if (bidRequest.getDevice() != null) {
            GuangDianTongDevice device = new GuangDianTongDevice();
            device.setDeviceId(bidRequest.getDevice().getDid());
            device.setDeviceIdMd5(bidRequest.getDevice().getDidmd5());
            device.setDeviceType(getDeviceType(bidRequest.getDevice().getOs()));
            device.setOsType(getOsType(bidRequest.getDevice().getOs()));
            device.setOsVersion(bidRequest.getDevice().getOsv());
            device.setBrand(bidRequest.getDevice().getMake());
            device.setModel(bidRequest.getDevice().getModel());
            device.setScreenWidth(bidRequest.getDevice().getW());
            device.setScreenHeight(bidRequest.getDevice().getH());
            device.setIp(bidRequest.getDevice().getIp());
            device.setUserAgent(bidRequest.getDevice().getUa());
            request.setDevice(device);
        }
        
        // 设置应用信息
        if (bidRequest.getApp() != null) {
            GuangDianTongApp app = new GuangDianTongApp();
            app.setAppId(bidRequest.getApp().getId());
            app.setAppName(bidRequest.getApp().getName());
            app.setPackageName(bidRequest.getApp().getBundle());
            app.setVersion(bidRequest.getApp().getVer());
            request.setApp(app);
        }
        
        // 设置用户信息
        if (bidRequest.getUser() != null) {
            GuangDianTongUser user = new GuangDianTongUser();
            user.setUserId(bidRequest.getUser().getId());
            user.setUserIdMd5(bidRequest.getUser().getIdmd5());
            request.setUser(user);
        }
        
        // 设置底价
        if (imp.getBidfloor() != null) {
            request.setBidFloor(imp.getBidfloor().intValue());
        }
        
        request.setImpid(imp.getId());
        request.setTagid(imp.getTagid());
        
        return request;
    }

    public FullBidResponse convertResponse(
        GuangDianTongRequest request,
        GuangDianTongResponse response,
        FullBidRequest bidRequest,
        BiddingSlot slot
    ) {
        if (response == null || response.getAds() == null || response.getAds().isEmpty()) {
            return null;
        }
        
        GuangDianTongAd ad = response.getAds().get(0);
        if (ad == null || !StringUtils.hasText(ad.getAdUrl())) {
            return null;
        }
        
        FullBidResponse bidResponse = FullBidResponse.builder()
            .id(bidRequest.getId())
            .bidid(generateBidId())
            .impid(request.getImpid())
            .tagid(request.getTagid())
            .bidPrice(BigDecimal.valueOf(ad.getPrice() != null ? ad.getPrice() : 0))
            .basePrice(BigDecimal.valueOf(ad.getPrice() != null ? ad.getPrice() : 0))
            .build();
        
        // 设置创意信息
        bidResponse.setNurl(ad.getAdUrl());
        
        return bidResponse;
    }

    private String getAdType(Integer slotTypeId) {
        if (slotTypeId == null) {
            return "BANNER";
        }
        // 1-横幅（banner）2-开屏（splashscreen）3-插屏（interstitial）4-原生（native）5-视频（video）
        return switch (slotTypeId) {
            case 1 -> "BANNER";
            case 2 -> "SPLASH";
            case 3 -> "INTERSTITIAL";
            case 4 -> "NATIVE";
            case 5 -> "VIDEO";
            default -> "BANNER";
        };
    }

    private String getDeviceType(String os) {
        if (os == null) {
            return "UNKNOWN";
        }
        String osLower = os.toLowerCase();
        if (osLower.contains("android")) {
            return "PHONE";
        } else if (osLower.contains("ios")) {
            return "PHONE";
        }
        return "UNKNOWN";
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

    // 广点通请求/响应数据结构（简化版）
    @Data
    public static class GuangDianTongRequest {
        private String requestId;
        private GuangDianTongPlacement placement;
        private GuangDianTongDevice device;
        private GuangDianTongApp app;
        private GuangDianTongUser user;
        private Integer bidFloor;
        private String impid;
        private String tagid;
    }

    @Data
    public static class GuangDianTongPlacement {
        private String placementId;
        private String adType;
        private Integer width;
        private Integer height;
    }

    @Data
    public static class GuangDianTongDevice {
        private String deviceId;
        private String deviceIdMd5;
        private String deviceType;
        private String osType;
        private String osVersion;
        private String brand;
        private String model;
        private Integer screenWidth;
        private Integer screenHeight;
        private String ip;
        private String userAgent;
    }

    @Data
    public static class GuangDianTongApp {
        private String appId;
        private String appName;
        private String packageName;
        private String version;
    }

    @Data
    public static class GuangDianTongUser {
        private String userId;
        private String userIdMd5;
    }

    @Data
    public static class GuangDianTongResponse {
        private Integer code;
        private String message;
        private List<GuangDianTongAd> ads;
    }

    @Data
    public static class GuangDianTongAd {
        private String adId;
        private String adUrl;
        private Integer price;
        private String title;
        private String description;
        private String iconUrl;
    }
}

