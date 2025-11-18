package com.dezhong.adx.rtb.controller.jiguang;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.controller.BaseBidAdapter;
import com.dezhong.adx.rtb.controller.jiguang.enums.JiGuangMacroEnum;
import com.dezhong.adx.rtb.controller.jiguang.enums.JiGuangMatchObject;
import com.dezhong.adx.rtb.controller.jiguang.protobuf.JiGuangRtb;
import com.dezhong.adx.rtb.controller.jiguang.res.bean.JiGuangAdmBeanRes;
import com.dezhong.adx.rtb.util.AesUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.util.StringUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.*;

/**
 * @author Szl
 * @date 2022/6/6 14:41
 */
public class JiGuangBidAdapter extends BaseBidAdapter {
//    private static List<Integer> support_ad_type = new ArrayList<>();
    private static List<Integer> support_ad_style = new ArrayList<>();

    public static BidRequest getBidRequest(JiGuangRtb.BidRequest req) {
        BidRequest bidRequest = new BidRequest();
        bidRequest.setId(req.getReqId());
        if (req.getTest()) {
            bidRequest.setTest(1);
        } else {
            bidRequest.setTest(0);
        }
        setDevice(req, bidRequest);
        setApp(req, bidRequest);
        setImp(req, bidRequest);
        return bidRequest;
    }

    private static void setApp(JiGuangRtb.BidRequest req, BidRequest bidRequest) {
        JiGuangRtb.BidRequest.App reqApp = req.getApp();
        App app = App.builder()
                .id(reqApp.getId())
                .bundle(reqApp.getBundle())
                .name("test")
                .ver("1.1")
                .build();
        bidRequest.setApp(app);
    }

    /**
     * 手动设置 Device 实体
     *
     * @param req        APUSBidReq
     * @param bidRequest BidRequest
     */
    private static void setDevice(JiGuangRtb.BidRequest req, BidRequest bidRequest) {
        JiGuangRtb.BidRequest.Device reqDevice = req.getDevice();
        Device device = Device.builder()
                .make(reqDevice.getBrand())
                .model(reqDevice.getModel())
                .os(JiGuangMatchObject.matchOsType(reqDevice.getOs()))
                .osv(reqDevice.getOsVersion())
                .did(reqDevice.getImeiMd5())
                .didmd5(reqDevice.getImeiMd5())
                .dpid(reqDevice.getAndroidIdMd5())
                .dpidmd5(reqDevice.getAndroidIdMd5())
                .mac(reqDevice.getMacMd5())
                .macmd5(reqDevice.getMacMd5())
                .oaid(reqDevice.getOaIdMd5())
                .oaidmd5(reqDevice.getOaIdMd5())
                .idfa(reqDevice.getIdfaMd5())
                .idfamd5(reqDevice.getIdfaMd5())
                .ip(reqDevice.getIp())
                .connectiontype(JiGuangMatchObject.matchConnectionType(reqDevice.getConnectionType()))

                .build();
        bidRequest.setDevice(device);
    }

    /**
     * 手动设置 imp实体
     *
     * @param req        APUSBidReq
     * @param bidRequest BidRequest
     */
    private static void setImp(JiGuangRtb.BidRequest req, BidRequest bidRequest) {
        if (ObjectUtil.isNotEmpty(req) && CollectionUtil.isNotEmpty(req.getImpressionsList())) {
            for (JiGuangRtb.BidRequest.Impression impression : req.getImpressionsList()) {
                for (Integer adStyle : impression.getSupportAdStyleList()) {
                        if (adStyle == 91) {
                            bidRequest.setImp(Collections.singletonList(setImpAdaptation(impression, bidRequest, 9182514, impression.getSupportAdType(0), adStyle)));
                            support_ad_style.add(adStyle);
                            return;
                        }else if (adStyle == 10006 || adStyle == 10010) {
                            bidRequest.setImp(Collections.singletonList(setImpAdaptation(impression, bidRequest, 9182514, impression.getSupportAdType(0), adStyle)));
                            support_ad_style.add(adStyle);
                            return;
                        }else if (adStyle == 10016) {
                            bidRequest.setImp(Collections.singletonList(setImpAdaptation(impression, bidRequest, 9182514, impression.getSupportAdType(0), adStyle)));
                            support_ad_style.add(adStyle);
                            return;
                        }else if (adStyle == 10025){
                            bidRequest.setImp(Collections.singletonList(setImpAdaptation(impression, bidRequest, 9182514, impression.getSupportAdType(0), adStyle)));
                            support_ad_style.add(adStyle);
                            return;
                        }
                }
            }

//    /**
//     * 手动设置 imp实体
//     *  @param req        APUSBidReq
//     * @param bidRequest BidRequest
//     */
//    private static void setImp(JiGuangRtb.BidRequest req, BidRequest bidRequest) {
//        if (ObjectUtil.isNotEmpty(req) && CollectionUtil.isNotEmpty(req.getImpressionsList())) {
//            SlotIndex slotIndex = new SlotIndex();
//            for (JiGuangRtb.BidRequest.Impression impression : req.getImpressionsList()){
//                Set<Slot> slots = slotIndex.getSlotListBySlotId(Objects.requireNonNull(JiGuangAdaptiveEnum.getTagid(impression.getAdSlotId())).getTagid());
//                if (CollectionUtil.isNotEmpty(slots)) {
//                    for (Integer adStyle : impression.getSupportAdStyleList()){
//                        if (slots.iterator().next().getSlotTypeId() == 1) {
//                            if (adStyle == 93) {
//                                setImpAdaptation(impression, bidRequest);
//                                support_ad_type.add(impression.getSupportAdType(0));
//                                support_ad_style.add(adStyle);
//                            }
//                            return;
//                        } else if (slots.iterator().next().getSlotTypeId() == 3) {
//                            if (adStyle == 10006 || adStyle == 10010) {
//                                setImpAdaptation(impression, bidRequest);
//                            }
//                            support_ad_type.add(impression.getSupportAdType(0));
//                            support_ad_style.add(adStyle);
//                            return;
//                        } else if (slots.iterator().next().getSlotTypeId() == 4) {
//                            if (adStyle == 10016) {
//                                setImpAdaptation(impression, bidRequest);
//                            }
//                            support_ad_type.add(impression.getSupportAdType(0));
//                            support_ad_style.add(adStyle);
//                            return;
//                        }
//                    }
//                }
//            }

//            req.getImpressionsList().forEach(impression -> {
//                Set<Slot> slots = slotIndex.getSlotListBySlotId(Objects.requireNonNull(JiGuangAdaptiveEnum.getTagid(impression.getAdSlotId())).getTagid());
//                if (CollectionUtil.isNotEmpty(slots)) {
//                    //判断是否有我们支持的广告类型
//                    impression.getSupportAdStyleList().forEach(adStyle -> {
//                        if (slots.iterator().next().getSlotTypeId() == 1) {
//                            if (adStyle == 93) {
//                                setImpAdaptation(impression, bidRequest);
//                            }
//                        } else if (slots.iterator().next().getSlotTypeId() == 3) {
//                            if (adStyle == 10006 || adStyle == 10010) {
//                                setImpAdaptation(impression, bidRequest);
//                            }
//                        } else if (slots.iterator().next().getSlotTypeId() == 4) {
//                            if (adStyle == 10016) {
//                                setImpAdaptation(impression, bidRequest);
//                            }
//                        }
//                        JiGuangRtb.BidRequest.Builder reqInfo = req.toBuilder();
//                        JiGuangRtb.BidRequest.Impression.Builder reqImp = impression.toBuilder();
//                        reqImp.getSupportAdStyleList().clear();
//                        reqImp.addAllSupportAdStyle(Collections.singletonList(adStyle));
//                        reqInfo.getImpressionsList().clear();
//                        reqInfo.addAllImpressions(Collections.singletonList(reqImp.build()));
//                        return reqInfo;
//                    });
//                }
//            });
        }
    }

    private static Imp setImpAdaptation(JiGuangRtb.BidRequest.Impression reqImp, BidRequest bidRequest, Integer slotId, Integer supportAdType, Integer supportAdStyle) {
//        JiGuangAdaptiveEnum target = JiGuangAdaptiveEnum.getTagid(reqImp.getAdSlotId());
//        if (!ObjectUtil.isNotEmpty(target)) {
//            return;
//        }
        Imp imp = new Imp();
        imp.setId(reqImp.getId());
        imp.setTagid(slotId);
        imp.setBidfloor(reqImp.getBidFloor());
        imp.setExt(ImpExt.builder().supportAdStyle(supportAdStyle).supportAdType(supportAdType).build());
        return imp;
    }

    public static JiGuangRtb.BidResponse getBidRes(JiGuangRtb.BidRequest jiGuangRequest, BidRequest bidRequest, BidResponse bidResponse) {
        Creative creative = bidResponse.getCreative();
        Map<EventTypeEnum, List<String>> trackMap = new HashMap<>();
        bidResponse.getTracking().forEach(item -> {
            List<String> callback = getTrackerUrlEncode(bidRequest, bidResponse, item);
            callback = macroSubstitution(callback, JiGuangMacroEnum.mappingResult());
            trackMap.put(item.getEvent(), callback);
        });

        Integer supportAdType = bidRequest.getImp().get(0).getExt().getSupportAdType();
        Integer supportAdStyle = bidRequest.getImp().get(0).getExt().getSupportAdStyle();

        String osType = null;
        if (ObjectUtil.isNotEmpty(jiGuangRequest.getDevice())) {
            if ("IOS".equals(jiGuangRequest.getDevice().getOs())) {
                osType = "IOS";
            } else if ("ANDROID".equals(jiGuangRequest.getDevice().getOs())) {
                osType = "ANDROID";
            }
        }

//        if (ObjectUtil.isNotEmpty(bidRequest) &&
//                ObjectUtil.isNotEmpty(bidRequest.getDevice()) &&
//                bidRequest.getDevice().getOs().equals(OsTypeEnum.ANDROID)) {
//            osType = "ANDROID";
//        } else if (ObjectUtil.isNotEmpty(bidRequest) &&
//                ObjectUtil.isNotEmpty(bidRequest.getDevice()) &&
//                bidRequest.getDevice().getOs().equals(OsTypeEnum.IOS)) {
//            osType = "IOS";
//        }

        String cid = bidResponse.getCrid() == null ? getCreativeMd5(bidResponse.getCreative()) : bidResponse.getCrid();
        JiGuangRtb.BidResponse.Adm.Builder jiGuangAdm = JiGuangRtb.BidResponse.Adm.newBuilder()
                .setAdvertiserId("200040_DeXin")
                .setCreativeId(cid)
                .setTitle(creative.getTitle())
                .setDesc(creative.getTextDesc())
                .addAllExposureMonitorUrl(trackMap.get(EventTypeEnum.IMP))
                .addAllClickMonitorUrl(trackMap.get(EventTypeEnum.CLICK));

        if (StringUtils.hasText(creative.getAppPkg()) &&
                StringUtils.hasText(creative.getAppPublisher()) &&
                StringUtils.hasText(creative.getAppVersionCode()) &&
                StringUtils.hasText(creative.getAppVersionName()) &&
                StringUtils.hasText(creative.getAppPrivacyAgreement()) &&
                StringUtils.hasText(creative.getAppUserRights())) {
            if ("ANDROID".equals(osType)) {
                jiGuangAdm.setPromotionType(8);
                jiGuangAdm.setDownloadLinkUrl(creative.getClickUrl());
            } else if ("IOS".equals(osType)) {
                jiGuangAdm.setPromotionType(7);
                jiGuangAdm.setDownloadLinkUrl(creative.getClickUrl());
//                jiGuangAdmBeanRes.setApp_id();
            }
            jiGuangAdm.setAppName(creative.getAppName());
            jiGuangAdm.setAppPkgName(creative.getAppPkg());
        } else {
            if (supportAdType == 1) {
                jiGuangAdm.setPromotionType(1);
                jiGuangAdm.setH5LinkUrl(creative.getClickUrl());
            } else if (supportAdType == 6) {
                jiGuangAdm.setPromotionType(6);
                if ("ANDROID".equals(osType)) {
                    jiGuangAdm.setAndroidLinkUrl(StringUtils.hasText(creative.getDeeplink()) ? creative.getDeeplink() : "");
                    jiGuangAdm.setAndroidBackupLinkUrl(StringUtils.hasText(creative.getClickUrl()) ? creative.getClickUrl() : "");
                } else if ("IOS".equals(osType)) {
                    jiGuangAdm.setIosLinkUrl(StringUtils.hasText(creative.getDeeplink()) ? creative.getDeeplink() : "");
                    jiGuangAdm.setIosBackupLinkUrl(StringUtils.hasText(creative.getClickUrl()) ? creative.getClickUrl() : "");
                }
            }
            jiGuangAdm.setCreativeStyle(support_ad_style.get(0));
            if (support_ad_style.get(0) == 91 || support_ad_style.get(0) == 10006 || support_ad_style.get(0) == 10010 || support_ad_style.get(0) == 10016){
                jiGuangAdm.setLargeIcon(bidResponse.getCreative().getImgUrl().get(0));
//                jiGuangAdm.setSmallIcon()
            }

//            if (StringUtils.hasText(creative.getDeeplink()) && StringUtils.hasText(creative.getClickUrl())) {
//                jiGuangAdm.setPromotionType(6);
//                if ("ANDROID".equals(osType)) {
//                    jiGuangAdm.setAndroidLinkUrl(StringUtils.hasText(creative.getDeeplink()) ? creative.getDeeplink() : "");
//                    jiGuangAdm.setAndroidBackupLinkUrl(StringUtils.hasText(creative.getClickUrl()) ? creative.getClickUrl() : "");
//                } else if ("IOS".equals(osType)) {
//                    jiGuangAdm.setIosLinkUrl(StringUtils.hasText(creative.getDeeplink()) ? creative.getDeeplink() : "");
//                    jiGuangAdm.setIosBackupLinkUrl(StringUtils.hasText(creative.getClickUrl()) ? creative.getClickUrl() : "");
//                }
//            } else {
//                jiGuangAdm.setPromotionType(1);
//                jiGuangAdm.setH5LinkUrl(creative.getClickUrl());
//            }
        }
        JiGuangRtb.BidResponse.Bid.Builder bidres = JiGuangRtb.BidResponse.Bid.newBuilder()
                .setImpressionId(bidResponse.getImpid())
                .setCreativeId(cid)
                .setPrice(bidResponse.getRealBidPrice())
                .setBidId(bidResponse.getId())
                .setAdm(jiGuangAdm.build());
        JiGuangRtb.BidResponse.Builder res = JiGuangRtb.BidResponse.newBuilder()
                .setReqId(bidRequest.getId())
                .addAllBid(Collections.singletonList(bidres.build()));
        support_ad_style.clear();
        return res.build();
    }

    private static JiGuangAdmBeanRes getAdm(BidRequest bidRequest, BidResponse bidResponse) {
        Creative creative = bidResponse.getCreative();

        Map<EventTypeEnum, List<String>> trackMap = new HashMap<>();
        bidResponse.getTracking().forEach(item -> {
            List<String> callback = getTrackerUrlEncode(bidRequest, bidResponse, item);
            callback = macroSubstitution(callback, JiGuangMacroEnum.mappingResult());
            trackMap.put(item.getEvent(), callback);
        });

        String osType = "";
        if (ObjectUtil.isNotEmpty(bidRequest) &&
                ObjectUtil.isNotEmpty(bidRequest.getDevice()) &&
                bidRequest.getDevice().getOs().equals(OsTypeEnum.ANDROID)) {
            osType = "ANDROID";
        } else if (ObjectUtil.isNotEmpty(bidRequest) &&
                ObjectUtil.isNotEmpty(bidRequest.getDevice()) &&
                bidRequest.getDevice().getOs().equals(OsTypeEnum.IOS)) {
            osType = "IOS";
        }

        JiGuangAdmBeanRes jiGuangAdmBeanRes = JiGuangAdmBeanRes.builder()
                .advertiser_id("dezhong")
                .creative_id(bidResponse.getCrid() == null ? getCreativeMd5(bidResponse.getCreative()) : bidResponse.getCrid())
                .title(creative.getTitle())
                .desc(creative.getTextDesc())
                .exposure_monitor_url(trackMap.get(EventTypeEnum.IMP))
                .click_monitor_url(trackMap.get(EventTypeEnum.CLICK))
                .build();
        if (StringUtils.hasText(creative.getAppPkg()) &&
                StringUtils.hasText(creative.getAppPublisher()) &&
                StringUtils.hasText(creative.getAppVersionCode()) &&
                StringUtils.hasText(creative.getAppVersionName()) &&
                StringUtils.hasText(creative.getAppPrivacyAgreement()) &&
                StringUtils.hasText(creative.getAppUserRights())) {
            if ("ANDROID".equals(osType)) {
                jiGuangAdmBeanRes.setPromotion_type(8);
                jiGuangAdmBeanRes.setDownload_link_url(creative.getClickUrl());
            } else if ("IOS".equals(osType)) {
                jiGuangAdmBeanRes.setPromotion_type(7);
                jiGuangAdmBeanRes.setDownload_link_url(creative.getClickUrl());
//                jiGuangAdmBeanRes.setApp_id();
            }
            jiGuangAdmBeanRes.setApp_name(creative.getAppName());
            jiGuangAdmBeanRes.setApp_pkg_name(creative.getAppPkg());
        } else {
            if (StringUtils.hasText(creative.getDeeplink()) && StringUtils.hasText(creative.getClickUrl())) {
                jiGuangAdmBeanRes.setPromotion_type(6);
                if ("ANDROID".equals(osType)) {
                    jiGuangAdmBeanRes.setAndroid_link_url(StringUtils.hasText(creative.getDeeplink()) ? creative.getDeeplink() : "");
                    jiGuangAdmBeanRes.setAndroid_backup_link_url(StringUtils.hasText(creative.getClickUrl()) ? creative.getClickUrl() : "");
                } else if ("IOS".equals(osType)) {
                    jiGuangAdmBeanRes.setIos_link_url(StringUtils.hasText(creative.getDeeplink()) ? creative.getDeeplink() : "");
                    jiGuangAdmBeanRes.setIos_backup_link_url(StringUtils.hasText(creative.getClickUrl()) ? creative.getClickUrl() : "");
                }
            } else {
                jiGuangAdmBeanRes.setPromotion_type(1);
                jiGuangAdmBeanRes.setH5_link_url(creative.getClickUrl());
            }
        }
        return jiGuangAdmBeanRes;
    }

    public static void main(String[] args) throws UnsupportedEncodingException {
        String ys = AesUtil.encryptBase64("18123", "1234567890qazwsx", "", "AES/ECB/PKCS5Padding");
        String urle = URLEncoder.encode(ys, "UTF-8");
        String urld = URLDecoder.decode(urle, "UTF-8");
        String jg = AesUtil.decryptBase64(URLDecoder.decode(urle, "UTF-8"), "1234567890qazwsx", "", "AES/ECB/PKCS5Padding");
        System.out.println("加密原始数据：" + ys);
        System.out.println("加密后URLEncoder之后的数据：" + urle);
        System.out.println("URLEncoder解密之后：" + urld);
        System.out.println("解密后的结果：" + jg);
        List<Integer> aa = new ArrayList<>();
        aa.add(1);
        aa.add(2);
        aa.add(3);
        aa.add(4);
        Collections.shuffle(aa);
//        System.out.println(aa.get(0));
    }
}
