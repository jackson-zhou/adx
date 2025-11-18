package com.adx.rtb.domain.dsp.adapter.duomeng;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.bid.model.Impression;
import com.adx.rtb.domain.creative.model.Creative;
import com.adx.rtb.domain.dsp.adapter.duomeng.enums.*;
import com.adx.rtb.domain.dsp.adapter.duomeng.protobuf.DuoMengRtb;
import com.adx.rtb.domain.slot.model.BiddingSlot;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

/**
 * 多盟参数适配器
 * 迁移自旧代码的 DuoMengParamAdapter
 */
@Slf4j
@Component
public class DuoMengParamAdapter {

    /**
     * 转换请求格式
     */
    public DuoMengRequest convertRequest(FullBidRequest bidRequest, BiddingSlot slot) {
        try {
            if (bidRequest.getImp() == null || bidRequest.getImp().isEmpty()) {
                return null;
            }

            Impression imp = bidRequest.getImp().get(0);
            String strId = upset(System.currentTimeMillis() + getRandomNickname(5));

            DuoMengRtb.RTBAdsRequest.Builder req = DuoMengRtb.RTBAdsRequest.newBuilder();
            req.setReqId(Long.parseLong(strId));
            req.setDevice(setDevice(bidRequest.getDevice()));
            req.setApp(setApp(bidRequest.getApp(), bidRequest.getDevice()));
            req.setIsDeeplink(true);
            req.addImp(setImp(imp, slot, strId));
            req.setReqTms(System.currentTimeMillis());

            DuoMengRequest duoMengReq = new DuoMengRequest();
            duoMengReq.setPdFormat(req);
            duoMengReq.setRofit(imp.getRofit() != null ? imp.getRofit() : 0);
            duoMengReq.setBidfloor(imp.getBidfloor() != null ? imp.getBidfloor().intValue() : 0);
            duoMengReq.setImpid(imp.getId());
            duoMengReq.setTagid(imp.getTagid());

            return duoMengReq;
        } catch (Exception e) {
            log.error("多盟请求转换失败", e);
            return null;
        }
    }

    /**
     * 转换响应格式
     */
    public FullBidResponse convertResponse(DuoMengRequest req, DuoMengRtb.RTBAdsResponse res, FullBidRequest bidRequest, BiddingSlot slot) {
        try {
            if (res == null || res.getInfoCount() == 0 || 
                res.getInfo(0).getSeatCount() == 0 || 
                res.getInfo(0).getSeat(0).getAdCount() == 0) {
                return null;
            }

            DuoMengRtb.RTBAdsResponseInfo.Seat.Ad ad = res.getInfo(0).getSeat(0).getAd(0);

            // 构建响应
            FullBidResponse bidResponse = FullBidResponse.builder()
                    .id(bidRequest.getId())
                    .bidid(generateBidId())
                    .impid(req.getImpid())
                    .tagid(req.getTagid())
                    .bidPrice(BigDecimal.valueOf(req.getBidfloor()))
                    .basePrice(BigDecimal.valueOf(ad.getBidPrice()))
                    .rofit(req.getRofit())
                    .slot(slot.getSlotId() != null ? com.adx.rtb.domain.slot.model.Slot.builder().slotId(slot.getSlotId()).build() : null)
                    .nurls(ad.getWinNoticeUrlList())
                    .build();

            // 构建创意
            Creative.CreativeBuilder creativeBuilder = Creative.builder()
                    .title(ad.getMaterial() != null ? ad.getMaterial().getTitle() : null)
                    .textDesc(ad.getMaterial() != null ? ad.getMaterial().getDescription() : null);

            if (ad.getMaterial() != null) {
                int width = ad.getMaterial().getWidth();
                if (width > 0) {
                    creativeBuilder.width(String.valueOf(width));
                }
                int height = ad.getMaterial().getHeight();
                if (height > 0) {
                    creativeBuilder.height(String.valueOf(height));
                }
            }

            // 设置点击URL
            String clickUrl = null;
            if (StringUtils.hasText(ad.getClickThroughUrl())) {
                clickUrl = ad.getClickThroughUrl();
            } else if (StringUtils.hasText(ad.getLandingUrl())) {
                clickUrl = ad.getLandingUrl();
            } else if (StringUtils.hasText(ad.getDownloadUrl())) {
                clickUrl = ad.getDownloadUrl();
            }
            if (clickUrl != null) {
                creativeBuilder.landingPage(clickUrl);
            }

            // 设置Deeplink
            if (StringUtils.hasText(ad.getDeeplinkUrl())) {
                creativeBuilder.deeplink(ad.getDeeplinkUrl());
            } else if (StringUtils.hasText(ad.getUniversalLink())) {
                creativeBuilder.deeplink(ad.getUniversalLink());
            }

            // 设置应用信息
            if (StringUtils.hasText(ad.getAppName())) {
                creativeBuilder.appPkg(ad.getPackageName());
            }

            // 设置小程序信息
            if (StringUtils.hasText(ad.getMiniAppName())) {
                // 小程序ID和路径可以存储在扩展字段中
            }

            // 设置图片
            List<String> imgs = new ArrayList<>();
            if (ad.getMaterial() != null && ad.getMaterial().getImgUrlsCount() > 0) {
                imgs.addAll(ad.getMaterial().getImgUrlsList());
            }
            if (ad.getMaterial() != null && StringUtils.hasText(ad.getMaterial().getVideoUrl())) {
                creativeBuilder.videoUrl(ad.getMaterial().getVideoUrl());
                if (StringUtils.hasText(ad.getMaterial().getVideoCover())) {
                    imgs.add(ad.getMaterial().getVideoCover());
                }
                int duration = ad.getMaterial().getVideoDuration();
                if (duration > 0) {
                    creativeBuilder.duration(duration);
                }
            }
            if (!imgs.isEmpty()) {
                creativeBuilder.imgUrl(String.join(",", imgs));
            }

            bidResponse.setCreative(creativeBuilder.build());
            return bidResponse;
        } catch (Exception e) {
            log.error("多盟响应转换失败", e);
            return null;
        }
    }

    private DuoMengRtb.RTBAdsRequest.Impression setImp(Impression imp, BiddingSlot slot, String strId) {
        DuoMengRtb.RTBAdsRequest.Impression.Builder impRe = DuoMengRtb.RTBAdsRequest.Impression.newBuilder();
        
        try {
            int impId = Integer.parseInt(strId.substring(0, Math.min(9, strId.length())));
            impRe.setId(impId);
        } catch (Exception e) {
            impRe.setId((int) System.currentTimeMillis() % 1000000000);
        }

        // 解析模板ID
        if (StringUtils.hasText(slot.getDspSlotExt())) {
            String[] templateIds = slot.getDspSlotExt().split("[,，]");
            List<Long> templateIdList = new ArrayList<>();
            for (String templateId : templateIds) {
                if (StringUtils.hasText(templateId)) {
                    try {
                        templateIdList.add(Long.parseLong(templateId.trim()));
                    } catch (NumberFormatException e) {
                        log.warn("模板ID格式错误: {}", templateId);
                    }
                }
            }
            impRe.addAllTemplateId(templateIdList);
        }

        impRe.setAdslotId(slot.getDspSlotCode() != null ? slot.getDspSlotCode() : "");

        if (imp.getBidfloor() != null && imp.getRofit() != null) {
            int bidfloor = imp.getBidfloor().intValue();
            int rofit = imp.getRofit();
            if (bidfloor > 0 && rofit > 0) {
                impRe.setBidFloor(bidfloor + rofit);
            }
        }

        return impRe.build();
    }

    private DuoMengRtb.RTBAdsRequest.App setApp(com.adx.rtb.domain.bid.model.App app, com.adx.rtb.domain.bid.model.Device device) {
        if (app == null || device == null) {
            return null;
        }
        return DuoMengRtb.RTBAdsRequest.App.newBuilder()
                .setAppName(StringUtils.hasText(app.getName()) ? app.getName() : "")
                .setPackageName(StringUtils.hasText(app.getBundle()) ? app.getBundle() : "")
                .setAppVersion(StringUtils.hasText(app.getVer()) ? app.getVer() : "")
                .build();
    }

    private DuoMengRtb.RTBAdsRequest.Device setDevice(com.adx.rtb.domain.bid.model.Device device) {
        if (device == null) {
            return null;
        }
        DuoMengRtb.RTBAdsRequest.Device.Builder deviceBuilder = DuoMengRtb.RTBAdsRequest.Device.newBuilder()
                .setIp(StringUtils.hasText(device.getIp()) ? device.getIp() : "")
                .setUserAgent(StringUtils.hasText(device.getUa()) ? device.getUa() : "")
                .setIdfa(StringUtils.hasText(device.getIdfa()) ? device.getIdfa() : "")
                .setIdfaMd5(StringUtils.hasText(device.getIdfamd5()) ? device.getIdfamd5() : "")
                .setImei(StringUtils.hasText(device.getDid()) ? device.getDid() : "")
                .setImeiMd5(StringUtils.hasText(device.getDidmd5()) ? device.getDidmd5() : "")
                .setOaid(StringUtils.hasText(device.getOaid()) ? device.getOaid() : "")
                .setOaidMd5(StringUtils.hasText(device.getOaidmd5()) ? device.getOaidmd5() : "")
                .setAndroidId(StringUtils.hasText(device.getDpid()) ? device.getDpid() : "")
                .setDeviceType(DuoMengDeviceTypeEnum.match(device.getDevicetype()))
                .setBrand(StringUtils.hasText(device.getMake()) ? device.getMake() : "")
                .setModel(StringUtils.hasText(device.getModel()) ? device.getModel() : "")
                .setOs(DuoMengOsTypeEnum.match(device.getOs()))
                .setOsv(StringUtils.hasText(device.getOsv()) ? device.getOsv() : "")
                .setNetwork(DuoMengConnectionTypeReqEnum.match(device.getConnectiontype()))
                .setOperator(DuoMengCarrierTypeReqEnum.match(device.getCarrier()))
                .setWidth(device.getW() != null ? device.getW() : 0)
                .setHeight(device.getH() != null ? device.getH() : 0)
                .setOrientation(DuoMengOrientationEnum.match(device.getOrientation()))
                .setMac(StringUtils.hasText(device.getMac()) ? device.getMac() : "0:0:0:0:0");

        // 设置地理位置
        if (device.getGeo() != null) {
            DuoMengRtb.RTBAdsRequest.Device.Geo.Builder geoBuilder = DuoMengRtb.RTBAdsRequest.Device.Geo.newBuilder();
            Double lat = device.getGeo().getLat();
            if (lat != null) {
                geoBuilder.setLat(lat);
            } else {
                geoBuilder.setLat(0.0);
            }
            Double lon = device.getGeo().getLon();
            if (lon != null) {
                geoBuilder.setLon(lon);
            } else {
                geoBuilder.setLon(0.0);
            }
            deviceBuilder.setGeo(geoBuilder.build());
        } else {
            deviceBuilder.setGeo(DuoMengRtb.RTBAdsRequest.Device.Geo.newBuilder()
                    .setLat(0.0)
                    .setLon(0.0)
                    .build());
        }

        return deviceBuilder.build();
    }

    private String generateBidId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    private String upset(String str) {
        char[] arr = str.toCharArray();
        Random r = new Random();
        for (int i = 0; i < arr.length; i++) {
            int index = r.nextInt(arr.length);
            char temp = arr[i];
            arr[i] = arr[index];
            arr[index] = temp;
        }
        return new String(arr);
    }

    private String getRandomNickname(int length) {
        StringBuilder val = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            val.append(random.nextInt(10));
        }
        return val.toString();
    }

    /**
     * 多盟请求包装类
     */
    public static class DuoMengRequest {
        private DuoMengRtb.RTBAdsRequest.Builder pdFormat;
        private Integer rofit;
        private Integer bidfloor;
        private String impid;
        private String tagid;

        public DuoMengRtb.RTBAdsRequest.Builder getPdFormat() {
            return pdFormat;
        }

        public void setPdFormat(DuoMengRtb.RTBAdsRequest.Builder pdFormat) {
            this.pdFormat = pdFormat;
        }

        public Integer getRofit() {
            return rofit;
        }

        public void setRofit(Integer rofit) {
            this.rofit = rofit;
        }

        public Integer getBidfloor() {
            return bidfloor;
        }

        public void setBidfloor(Integer bidfloor) {
            this.bidfloor = bidfloor;
        }

        public String getImpid() {
            return impid;
        }

        public void setImpid(String impid) {
            this.impid = impid;
        }

        public String getTagid() {
            return tagid;
        }

        public void setTagid(String tagid) {
            this.tagid = tagid;
        }
    }
}

