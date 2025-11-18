package com.adx.rtb.domain.dsp.adapter.youxuan;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.bid.model.Impression;
import com.adx.rtb.domain.slot.model.BiddingSlot;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * 优选参数适配器
 * 迁移自旧代码的 YouXuanParamAdapter
 */
@Slf4j
@Component
public class YouXuanParamAdapter {

    /**
     * 转换请求格式
     */
    public YouXuanRequest convertRequest(FullBidRequest bidRequest, BiddingSlot slot) {
        if (bidRequest.getImp() == null || bidRequest.getImp().isEmpty()) {
            return null;
        }

        Impression imp = bidRequest.getImp().get(0);

        YouXuanRequest request = new YouXuanRequest();
        request.setId(UUID.randomUUID().toString().replace("-", ""));
        request.setVersion("2.0");

        // 设置应用信息
        if (bidRequest.getApp() != null) {
            YouXuanAppReq appReq = new YouXuanAppReq();
            appReq.setBundle(bidRequest.getApp().getBundle());
            appReq.setName(bidRequest.getApp().getName());
            appReq.setVersion(bidRequest.getApp().getVer());
            request.setApp(appReq);
        }

        // 设置设备信息
        if (bidRequest.getDevice() != null) {
            YouXuanDeviceReq deviceReq = new YouXuanDeviceReq();
            deviceReq.setOs(getOsType(bidRequest.getDevice().getOs()));
            deviceReq.setOsv(bidRequest.getDevice().getOsv());
            deviceReq.setDid(bidRequest.getDevice().getDid());
            deviceReq.setDidmd5(bidRequest.getDevice().getDidmd5());
            deviceReq.setOid(bidRequest.getDevice().getOaid());
            deviceReq.setOidmd5(bidRequest.getDevice().getOaidmd5());
            deviceReq.setIp(bidRequest.getDevice().getIp());
            deviceReq.setUa(bidRequest.getDevice().getUa());
            deviceReq.setMake(bidRequest.getDevice().getMake());
            deviceReq.setModel(bidRequest.getDevice().getModel());
            deviceReq.setScreenwidth(bidRequest.getDevice().getW());
            deviceReq.setScreenheight(bidRequest.getDevice().getH());
            request.setDevice(deviceReq);
        }

        // 设置广告位信息
        YouXuanImpReq impReq = new YouXuanImpReq();
        impReq.setId(imp.getId());
        impReq.setTagid(slot.getDspSlotCode());
        
        // 计算底价（底价 + 利润）
        double bidfloor = imp.getBidfloor() != null ? imp.getBidfloor().doubleValue() : 0.0;
        int rofit = imp.getRofit() != null ? imp.getRofit() : 0;
        impReq.setBidfloor(bidfloor + rofit);
        impReq.setIsdeeplink(true);
        impReq.setIsdownload(true);

        // 设置原生广告信息（简化实现）
        YouXuanNativeReq nativeReq = new YouXuanNativeReq();
        nativeReq.setLayout(3); // 默认信息流广告
        List<YouXuanAssetReq> assets = new ArrayList<>();
        YouXuanAssetReq assetReq = new YouXuanAssetReq();
        assetReq.setId(1);
        assetReq.setIsrequired(1);
        YouXuanImgReq imgReq = new YouXuanImgReq();
        imgReq.setType(3); // main image
        if (imp.getW() != null) {
            imgReq.setWmin(imp.getW());
        }
        if (imp.getH() != null) {
            imgReq.setHmin(imp.getH());
        }
        assetReq.setImg(imgReq);
        assets.add(assetReq);
        nativeReq.setAssets(assets);
        impReq.setNativex(nativeReq);

        request.setImp(Collections.singletonList(impReq));
        request.setBidfloor(bidfloor);
        request.setRofit(rofit);
        request.setImpid(imp.getId());
        request.setTagid(imp.getTagid());

        return request;
    }

    /**
     * 转换响应格式
     */
    public FullBidResponse convertResponse(YouXuanRequest request, YouXuanResponse response, 
                                          FullBidRequest bidRequest, BiddingSlot slot) {
        if (response == null || response.getSeatbid() == null || 
            response.getSeatbid().getBid() == null || response.getSeatbid().getBid().isEmpty()) {
            return null;
        }

        YouXuanBidRes bidRes = response.getSeatbid().getBid().get(0);
        
        FullBidResponse fullResponse = FullBidResponse.builder()
                .id(bidRequest.getId())
                .bidid(response.getBidid())
                .impid(request.getImpid())
                .tagid(request.getTagid())
                .bidPrice(bidRes.getPrice() != null ? BigDecimal.valueOf(bidRes.getPrice()) : BigDecimal.ZERO)
                .basePrice(bidRes.getPrice() != null ? BigDecimal.valueOf(bidRes.getPrice()) : BigDecimal.ZERO)
                .rofit(request.getRofit())
                .nurl(bidRes.getNurl())
                .build();

        // 构建创意信息（简化实现）
        if (bidRes.getAdmobject() != null && bidRes.getAdmobject().getNativex() != null) {
            com.adx.rtb.domain.creative.model.Creative creative = 
                com.adx.rtb.domain.creative.model.Creative.builder()
                    .landingPage(bidRes.getTarget())
                    .deeplink(bidRes.getDeeplink())
                    .build();
            
            // 处理原生广告素材
            List<String> imgs = new ArrayList<>();
            if (bidRes.getAdmobject().getNativex().getAssets() != null) {
                for (YouXuanAssetRes asset : bidRes.getAdmobject().getNativex().getAssets()) {
                    if (asset.getImg() != null && StringUtils.hasText(asset.getImg().getUrl())) {
                        imgs.add(asset.getImg().getUrl());
                    }
                    if (asset.getTitle() != null && StringUtils.hasText(asset.getTitle().getText())) {
                        creative.setTitle(asset.getTitle().getText());
                    }
                    if (asset.getData() != null && StringUtils.hasText(asset.getData().getValue())) {
                        creative.setTextDesc(asset.getData().getValue());
                    }
                }
            }
            // TODO: 设置图片URL列表（需要扩展Creative模型）
            fullResponse.setCreative(creative);
        }

        return fullResponse;
    }

    /**
     * 获取操作系统类型
     */
    private String getOsType(String os) {
        if (os == null) {
            return "android";
        }
        String osLower = os.toLowerCase();
        if (osLower.contains("ios") || osLower.contains("iphone") || osLower.contains("ipad")) {
            return "ios";
        }
        return "android";
    }

    // ========== 内部DTO类 ==========

    @Data
    public static class YouXuanRequest {
        private String id;
        private String version;
        private List<YouXuanImpReq> imp;
        private YouXuanAppReq app;
        private YouXuanDeviceReq device;
        private Double bidfloor;
        private Integer rofit;
        private String impid;
        private String tagid;
    }

    @Data
    public static class YouXuanResponse {
        private String id;
        private String bidid;
        private YouXuanSeatbidRes seatbid;
    }

    @Data
    public static class YouXuanSeatbidRes {
        private List<YouXuanBidRes> bid;
    }

    @Data
    public static class YouXuanBidRes {
        private String id;
        private String adid;
        private String crid;
        private String impid;
        private Double price;
        private String nurl;
        private String target;
        private String deeplink;
        private String universal_link;
        private YouXuanAdmobjectRes admobject;
        private YouXuanEventsRes events;
    }

    @Data
    public static class YouXuanAdmobjectRes {
        private YouXuanNativeRes nativex;
        private YouXuanVideoRes video;
    }

    @Data
    public static class YouXuanNativeRes {
        private List<YouXuanAssetRes> assets;
    }

    @Data
    public static class YouXuanAssetRes {
        private Integer id;
        private YouXuanTitleRes title;
        private YouXuanImgRes img;
        private YouXuanDataRes data;
        private YouXuanVideoExtRes video;
    }

    @Data
    public static class YouXuanTitleRes {
        private String text;
    }

    @Data
    public static class YouXuanImgRes {
        private String url;
        private Integer w;
        private Integer h;
        private Integer type;
    }

    @Data
    public static class YouXuanDataRes {
        private String label;
        private String value;
    }

    @Data
    public static class YouXuanVideoExtRes {
        private String url;
    }

    @Data
    public static class YouXuanVideoRes {
        private String url;
        private Integer w;
        private Integer h;
        private Integer duration;
    }

    @Data
    public static class YouXuanEventsRes {
        private List<String> imp_urls;
        private List<String> click_urls;
        private List<String> deeplink_urls;
        private List<String> deeplink_furls;
        private List<String> start_dod_urls;
        private List<String> finish_dod_urls;
        private List<String> start_install_urls;
        private List<String> finish_install_urls;
    }

    @Data
    public static class YouXuanImpReq {
        private String id;
        private String tagid;
        private Double bidfloor;
        private Boolean isdeeplink;
        private Boolean isdownload;
        private YouXuanNativeReq nativex;
    }

    @Data
    public static class YouXuanNativeReq {
        private Integer layout;
        private List<YouXuanAssetReq> assets;
    }

    @Data
    public static class YouXuanAssetReq {
        private Integer id;
        private Integer isrequired;
        private YouXuanImgReq img;
        private YouXuanTitleReq title;
        private YouXuanDataReq data;
    }

    @Data
    public static class YouXuanImgReq {
        private Integer type;
        private Integer wmin;
        private Integer hmin;
        private List<String> mimes;
    }

    @Data
    public static class YouXuanTitleReq {
        private Integer len;
    }

    @Data
    public static class YouXuanDataReq {
        private Integer type;
        private Integer len;
    }

    @Data
    public static class YouXuanAppReq {
        private String bundle;
        private String name;
        private String version;
    }

    @Data
    public static class YouXuanDeviceReq {
        private String os;
        private String osv;
        private String did;
        private String didmd5;
        private String oid;
        private String oidmd5;
        private String ip;
        private String ua;
        private String make;
        private String model;
        private Integer screenwidth;
        private Integer screenheight;
    }
}

