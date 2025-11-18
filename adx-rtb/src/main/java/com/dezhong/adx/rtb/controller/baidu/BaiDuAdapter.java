package com.dezhong.adx.rtb.controller.baidu;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.controller.BaseBidAdapter;
import com.dezhong.adx.rtb.controller.baidu.enums.BaiDuMacroEnum;
import com.dezhong.adx.rtb.controller.baidu.enums.BaiDuMatchObject;
import com.dezhong.adx.rtb.controller.baidu.protobuf.BaiDuRtb;
import com.dezhong.adx.rtb.index.impl.ChannelMapIndex;
import com.dezhong.adx.rtb.support.BidConfigure;
import com.dezhong.adx.rtb.util.DoubleClickCrypto;
import com.dezhong.adx.rtb.util.ObjectUtil;
import com.google.protobuf.ByteString;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.SignatureException;
import java.util.*;
import java.util.zip.CRC32;

/**
 * @author by szl on 2023/12/14 10:45.
 */
@Component
public class BaiDuAdapter extends BaseBidAdapter {
    public static DoubleClickCrypto.Price clickCrypto = null;
    @Resource
    private ChannelMapIndex channelMapIndex;

    static {
        try {
            DoubleClickCrypto.Keys keys = new DoubleClickCrypto.Keys(BidConfigure.baiDuEkey, BidConfigure.baiDuIkey);
            clickCrypto = new DoubleClickCrypto.Price(keys);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    BidRequest getBidRequest(BaiDuRtb.BidRequest rtbRequest, ChannelMapIndex channelMapIndex) {
        BidRequest bidRequest = new BidRequest();
        bidRequest.setId(rtbRequest.getId());
        bidRequest.setDevice(setDevice(rtbRequest));
        bidRequest.setImp(Collections.singletonList(setImp(rtbRequest, bidRequest, channelMapIndex)));
        bidRequest.setTest(rtbRequest.getIsTest() ? 0 : 1);
        return bidRequest;
    }

    private Imp setImp(BaiDuRtb.BidRequest rtbRequest, BidRequest bidRequest, ChannelMapIndex channelMapIndex) {
        if (ObjectUtil.isNotEmpty(rtbRequest) && CollectionUtil.isNotEmpty(rtbRequest.getAdslotList()) && ObjectUtil.isNotEmpty(rtbRequest.getAdslot(0))) {
            BaiDuRtb.BidRequest.AdSlot adSlot = rtbRequest.getAdslot(0);
            Integer tagId;
            if (rtbRequest.getTagIdCount() > 0) {
                tagId = channelMapIndex.get(rtbRequest.getTagId(0) + "_" + adSlot.getAdslotType() + "_" + bidRequest.getDevice().getOs());
            } else {
                tagId = channelMapIndex.get(adSlot.getAdslotType() + "_" + bidRequest.getDevice().getOs());
            }
            if (ObjectUtil.isEmpty(tagId)) {
                return null;
            }

            bidRequest.setApp(setApp(rtbRequest, tagId));

            return Imp.builder()
                    .id(rtbRequest.getId())
                    .tagid(tagId)
                    .bidfloor(adSlot.getMinimumCpm())
                    .build();
        }
        return null;
    }

    private App setApp(BaiDuRtb.BidRequest rtbRequest, Integer appId) {
        if (ObjectUtil.isNotEmpty(rtbRequest.getMobile()) && ObjectUtil.isNotEmpty(rtbRequest.getMobile().getMobileApp())) {
            BaiDuRtb.BidRequest.Mobile.MobileApp mobileApp = rtbRequest.getMobile().getMobileApp();
            return App.builder()
                    .id(String.valueOf(appId).substring(0, 5))
                    .name("百度")
                    .bundle(mobileApp.getAppBundleId())
                    .ver(mobileApp.getAppVersion())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 device 实体
     *
     * @param rtbRequest BaiDuRtb.BidRequest
     * @return Device
     */
    private Device setDevice(BaiDuRtb.BidRequest rtbRequest) {
        if (ObjectUtil.isEmpty(rtbRequest.getMobile())) {
            return null;
        }

        Geo geo = new Geo();
        String imei = null, oaid = null, caid = null, mac = null, androidId = null, idfa = null;
        BaiDuRtb.BidRequest.Mobile mobile = rtbRequest.getMobile();

        if (ObjectUtil.isNotEmpty(rtbRequest.getUserGeoInfo()) && CollectionUtil.isNotEmpty(rtbRequest.getUserGeoInfo().getUserCoordinateList()) && ObjectUtil.isEmpty(rtbRequest.getUserGeoInfo().getUserCoordinate(0))) {
            BaiDuRtb.BidRequest.Geo.Coordinate rtbGeo = rtbRequest.getUserGeoInfo().getUserCoordinate(0);
            geo.setLat(ObjectUtil.isNotEmpty(rtbGeo.getLatitude()) ? Double.parseDouble(String.valueOf(rtbGeo.getLatitude())) : 0);
            geo.setLon(ObjectUtil.isNotEmpty(rtbGeo.getLongitude()) ? Double.parseDouble(String.valueOf(rtbGeo.getLongitude())) : 0);
        }

        for (BaiDuRtb.BidRequest.Mobile.MobileID mobileID : mobile.getIdList()) {
            if (BaiDuRtb.BidRequest.Mobile.MobileID.IDType.IMEI.equals(mobileID.getType())) {
                imei = mobileID.getId();
            }
            if (BaiDuRtb.BidRequest.Mobile.MobileID.IDType.OAID.equals(mobileID.getType())) {
                oaid = mobileID.getId();
            }
            if (BaiDuRtb.BidRequest.Mobile.MobileID.IDType.CAID.equals(mobileID.getType())) {
                caid = mobileID.getId();
            }
            if (BaiDuRtb.BidRequest.Mobile.MobileID.IDType.MAC.equals(mobileID.getType())) {
                mac = mobileID.getId();
            }
        }

        for (BaiDuRtb.BidRequest.Mobile.ForAdvertisingID forAdvertisingID : mobile.getForAdvertisingIdList()) {
            if (BaiDuRtb.BidRequest.Mobile.ForAdvertisingID.IDType.ANDROID_ID.equals(forAdvertisingID.getType())) {
                androidId = forAdvertisingID.getId();
            }
            if (BaiDuRtb.BidRequest.Mobile.ForAdvertisingID.IDType.IDFA.equals(forAdvertisingID.getType())) {
                idfa = forAdvertisingID.getId();
            }
        }

        // 使用字符串拼接形成版本号
        // 使用 StringBuilder 构建字符串
        StringBuilder versionBuilder = new StringBuilder();

        // 添加 major
        if (ObjectUtil.isNotEmpty(mobile.getOsVersion().getOsVersionMajor())) {
            versionBuilder.append(mobile.getOsVersion().getOsVersionMajor());
        }

        // 添加 minor
        if (ObjectUtil.isNotEmpty(mobile.getOsVersion().getOsVersionMinor())) {
            // 如果已经添加了 major，再添加 minor 之前加点号
            if (versionBuilder.length() > 0) {
                versionBuilder.append(".");
            }
            versionBuilder.append(mobile.getOsVersion().getOsVersionMinor());
        }

        // 添加 micro
        if (ObjectUtil.isNotEmpty(mobile.getOsVersion().getOsVersionMicro())) {
            // 如果已经添加了 major 或 minor，再添加 micro 之前加点号
            if (versionBuilder.length() > 0) {
                versionBuilder.append(".");
            }
            versionBuilder.append(mobile.getOsVersion().getOsVersionMicro());
        }

        return Device.builder()
                .ip(rtbRequest.getIp())
                .ua(rtbRequest.getUserAgent())
                .language(rtbRequest.getDetectedLanguage())
                .geo(geo)
                .didmd5(imei)
                .oaid(oaid)
                .oaidmd5(StringUtils.hasText(oaid) ? DigestUtils.md5DigestAsHex(oaid.getBytes(StandardCharsets.UTF_8)) : null)
                .caid(caid)
                .mac(mac)
                .macmd5(StringUtils.hasText(mac) ? DigestUtils.md5DigestAsHex(mac.getBytes(StandardCharsets.UTF_8)) : null)
                .devicetype(BaiDuMatchObject.matchDeviceType(mobile.getDeviceType()))
                .os(BaiDuMatchObject.matchOsType(mobile.getPlatform()))
                .make(mobile.getBrand())
                .model(mobile.getModel())
                .osl(ObjectUtil.isEmpty(mobile.getSdkVersion()) ? matchOsl(versionBuilder.toString()) : Integer.parseInt(mobile.getSdkVersion()))
                .osv(versionBuilder.toString())
                .w(mobile.getScreenWidth())
                .h(mobile.getScreenHeight())
                .dip(ObjectUtil.isNotEmpty(mobile.getScreenDensity()) ? Double.parseDouble(String.valueOf(mobile.getScreenDensity())) : 0)
                .carrier(BaiDuMatchObject.matchCarrierType(mobile.getCarrierId()))
                .connectiontype(BaiDuMatchObject.matchConnectionType(mobile.getWirelessNetworkType()))
                .bootmark(ObjectUtil.isNotEmpty(mobile.getBootMark()) ? mobile.getBootMark().toStringUtf8() : null)
                .updatemark(ObjectUtil.isNotEmpty(mobile.getUpdateMark()) ? mobile.getUpdateMark().toStringUtf8() : null)
                .dpid(androidId)
                .dpidmd5(StringUtils.hasText(androidId) ? DigestUtils.md5DigestAsHex(androidId.getBytes(StandardCharsets.UTF_8)) : null)
                .idfa(idfa)
                .idfa(StringUtils.hasText(idfa) ? DigestUtils.md5DigestAsHex(idfa.getBytes(StandardCharsets.UTF_8)) : null)
                .romv(mobile.getRomVersion().toStringUtf8())
                .build();
    }

    BaiDuRtb.BidResponse getRtbResponse(BidResponse bidResponse, BidRequest bidRequest, BaiDuRtb.BidRequest rtbRequest) {
        return BaiDuRtb.BidResponse.newBuilder()
                .setId(rtbRequest.getId())
                .addAd(getAdSlot(bidResponse, bidRequest, rtbRequest))
                .build();

    }

    private BaiDuRtb.BidResponse.Ad getAdSlot(BidResponse bidResponse, BidRequest bidRequest, BaiDuRtb.BidRequest rtbRequest) {
        Creative creative = bidResponse.getCreative();
        BaiDuRtb.BidResponse.Ad.Builder ad = BaiDuRtb.BidResponse.Ad.newBuilder();
        ad.setAdvertiserId(Long.parseLong(channelMapIndex.getSlotInfoExt(bidResponse.getSlot().getSlotId())));
        ad.setSequenceId(1);
        ad.setImpid(rtbRequest.getAdslot(0).getId());
        ad.setWidth(ObjectUtil.isNotEmpty(creative.getWidth()) ? creative.getWidth() : bidResponse.getSlot().getDspId().equals(2001) ? Integer.parseInt(bidResponse.getSlot().getDspSlotCode().split("[_]")[1].split("[x]")[0]) : 0);
        ad.setHeight(ObjectUtil.isNotEmpty(creative.getHeight()) ? creative.getHeight() : bidResponse.getSlot().getDspId().equals(2001) ? Integer.parseInt(bidResponse.getSlot().getDspSlotCode().split("[_]")[1].split("[x]")[1]) : 0);
        ad.setLandingPage(creative.getClickUrl());
        ad.setMaxCpm(bidResponse.getRealBidPrice());
        ad.setLandingPage(extractDomain(creative.getClickUrl()));
        ad.setCategory(3301);
        ad.setBudgetType(0);
        ad.setChargeType(0);

        if (StringUtils.hasText(creative.getClickUrl())) {
            ad.addTargetUrl(creative.getClickUrl());
        }

        if (rtbRequest.getAdslot(0).getAdslotType() == 13 || rtbRequest.getAdslot(0).getAdslotType() == 46) {
            if (rtbRequest.getAdslot(0).getAdslotType() == 13) {
                ad.setNativeAd(getNativeAd(creative, bidResponse.getSlot()));
            }
            if (rtbRequest.getAdslot(0).getAdslotType() == 46) {
                ad.addMaterialInfo(getMaterialInfo(creative));
            }
            ad.setDeeplinkInfo(getDeeplinkInf(creative));

            if (StringUtils.hasText(creative.getVideoUrl())) {
                ad.setType(7);
            } else if (StringUtils.hasText(creative.getTitle()) && CollectionUtil.isNotEmpty(creative.getImgUrl())) {
                ad.setType(4);
            } else {
                ad.setType(1);
            }
        }

        if (rtbRequest.getAdslot(0).getAdslotType() == 11) {
            ad.addMetaInfoGroup(BaiDuRtb.BidResponse.Ad.MetaInfoGroup.newBuilder()
                    .addMetaInfo(getMetaInfo(creative, 11, bidResponse.getSlot().getDspSlotTypeId()))
                    .build());
        }

        if (rtbRequest.getAdslot(0).getAdslotType() == 28) {
            ad.addMetaInfoGroup(BaiDuRtb.BidResponse.Ad.MetaInfoGroup.newBuilder()
                    .addMetaInfo(getMetaInfo(creative, 28, bidResponse.getSlot().getDspSlotTypeId()))
                    .build());
        }

        bidResponse.getTracking().forEach(item -> {
            List<String> callback = getTrackerUrlEncode(bidRequest, bidResponse, item);
            callback = macroSubstitution(callback, BaiDuMacroEnum.mappingResult());
            // @formatter:off
            switch (item.getEvent()) {
                case IMP:
                    ad.addAllMonitorUrls(callback);
                case CLICK:
                    ad.addAllTargetUrl(callback);
            }
        });


        //设置 创意id
        CRC32 crc32 = new CRC32();
        crc32.update(getCreativeMd5(bidResponse.getCreative()).getBytes(StandardCharsets.UTF_8));
        ad.setCreativeId(crc32.getValue());


        if (rtbRequest.getAdslot(0).getAdslotType() != 46) {
            ad.setStyleType(rtbRequest.getAdslot(0).getAdslotType());
        }

        return ad.build();
    }

    private BaiDuRtb.BidResponse.Ad.MetaInfo getMetaInfo(Creative creative, Integer adSlotType, Integer slotTypeId) {
        BaiDuRtb.BidResponse.Ad.MetaInfo.Builder metaInfo = BaiDuRtb.BidResponse.Ad.MetaInfo.newBuilder();
        if (adSlotType.equals(11) && slotTypeId.equals(3)) {
            creative.getImgUrl().forEach(url -> {
                metaInfo.addImage(BaiDuRtb.BidResponse.Ad.MetaInfo.SrcMaterial.newBuilder()
                        .setType(100)
                        .setUrl(ByteString.copyFromUtf8(url))
                        .setWidth(creative.getWidth())
                        .setHeight(creative.getHeight())
                        .build());
            });
            metaInfo.addTitle(BaiDuRtb.BidResponse.Ad.MetaInfo.TxtMaterial.newBuilder().setTxt(ByteString.copyFromUtf8(creative.getTitle())).build());
            metaInfo.addDesc(BaiDuRtb.BidResponse.Ad.MetaInfo.TxtMaterial.newBuilder().setTxt(ByteString.copyFromUtf8(creative.getTextDesc())).build());
            metaInfo.setCreativeType(4);
        }

        if (adSlotType.equals(28) && slotTypeId.equals(5)) {
            creative.getImgUrl().forEach(url -> {
                metaInfo.addImage(BaiDuRtb.BidResponse.Ad.MetaInfo.SrcMaterial.newBuilder()
                        .setType(100)
                        .setUrl(ByteString.copyFromUtf8(url))
                        .setWidth(creative.getWidth())
                        .setHeight(creative.getHeight())
                        .build());
            });
            metaInfo.addVideo(BaiDuRtb.BidResponse.Ad.MetaInfo.SrcMaterial.newBuilder()
                    .setUrl(ByteString.copyFromUtf8(creative.getVideoUrl()))
                    .setWidth(creative.getVideoWidth())
                    .setHeight(creative.getVideoHeight())
                    .build());
            metaInfo.addTitle(BaiDuRtb.BidResponse.Ad.MetaInfo.TxtMaterial.newBuilder().setTxt(ByteString.copyFromUtf8(creative.getTitle())).build());
            metaInfo.addDesc(BaiDuRtb.BidResponse.Ad.MetaInfo.TxtMaterial.newBuilder().setTxt(ByteString.copyFromUtf8(creative.getTextDesc())).build());
            metaInfo.setCreativeType(7);
        }

        metaInfo.setDeeplinkInfo(getDeeplinkInf(creative));
        metaInfo.setActionInfo(BaiDuRtb.BidResponse.Ad.MetaInfo.ActionInfo.newBuilder()
                .setActionUrl(ByteString.copyFromUtf8(StringUtils.hasText(creative.getDeeplink()) ? creative.getDeeplink() : creative.getClickUrl()))
                .setLandingPage(ByteString.copyFromUtf8(Objects.requireNonNull(extractDomain(creative.getClickUrl()))))
                .setActionType(StringUtils.hasText(creative.getDeeplink()) ? 1024 : StringUtils.hasText(creative.getAppPkg()) ? 16 : 0)
                .build());
        return metaInfo.build();
    }

    private BaiDuRtb.BidResponse.Ad.MaterialInfo getMaterialInfo(Creative creative) {
        return BaiDuRtb.BidResponse.Ad.MaterialInfo.newBuilder()
                .setTitle(StringUtils.hasText(creative.getTitle()) ? creative.getTitle() : "")
                .setDesc(StringUtils.hasText(creative.getTextDesc()) ? creative.getTextDesc() : "")
                .setMaterialUrl(creative.getImgUrl().get(0))
                .build();
    }

    private BaiDuRtb.BidResponse.Ad.NativeAd getNativeAd(Creative creative, Slot slot) {
        BaiDuRtb.BidResponse.Ad.NativeAd.Builder nativeAd = BaiDuRtb.BidResponse.Ad.NativeAd.newBuilder();
        if (StringUtils.hasText(creative.getTitle())) {
            nativeAd.setTitle(ByteString.copyFromUtf8(creative.getTitle()));
        }

        if (StringUtils.hasText(creative.getTextDesc())) {
            nativeAd.setDesc(ByteString.copyFromUtf8(creative.getTextDesc()));
        } else {
            nativeAd.setDesc(ByteString.copyFromUtf8(creative.getTitle()));
        }

        if (CollectionUtil.isNotEmpty(creative.getImgUrl())) {
            List<BaiDuRtb.BidResponse.Ad.NativeAd.Image> images = new ArrayList<>();
            for (String url : creative.getImgUrl()) {
                images.add(BaiDuRtb.BidResponse.Ad.NativeAd.Image.newBuilder()
                        .setUrl(url)
                        .setWidth(ObjectUtil.isNotEmpty(creative.getWidth()) ? creative.getWidth() : slot.getDspId().equals(2001) ? Integer.parseInt(slot.getDspSlotCode().split("[_]")[1].split("[x]")[0]) : 0)
                        .setHeight(ObjectUtil.isNotEmpty(creative.getHeight()) ? creative.getHeight() : slot.getDspId().equals(2001) ? Integer.parseInt(slot.getDspSlotCode().split("[_]")[1].split("[x]")[1]) : 0)
                        .build());
            }
            nativeAd.addAllImage(images);
        }
        if (StringUtils.hasText(creative.getVideoUrl())) {
            nativeAd.setVideoUrl(creative.getVideoUrl());
            if (ObjectUtil.isNotEmpty(creative.getDuration())) {
                nativeAd.setVideoDuration(creative.getDuration());
            }
            nativeAd.setVideoWidth(ObjectUtil.isNotEmpty(creative.getVideoWidth()) ? creative.getVideoWidth() : 0);
            nativeAd.setVideoHeight(ObjectUtil.isNotEmpty(creative.getVideoHeight()) ? creative.getVideoHeight() : 0);
        }
        return nativeAd.build();
    }

    private BaiDuRtb.BidResponse.Ad.DeeplinkInfo getDeeplinkInf(Creative creative) {
        BaiDuRtb.BidResponse.Ad.DeeplinkInfo.Builder deeplinkInfo = BaiDuRtb.BidResponse.Ad.DeeplinkInfo.newBuilder();
        if (StringUtils.hasText(creative.getDeeplink())) {
            deeplinkInfo.setDeeplinkUrl(creative.getDeeplink());
        }
        if (StringUtils.hasText(creative.getClickUrl())) {
            deeplinkInfo.setFallbackUrl(creative.getClickUrl());
            deeplinkInfo.setFallbackType(1);
        }
        if (StringUtils.hasText(creative.getAppVersionCode())) {
            deeplinkInfo.setAppVersion(Integer.parseInt(creative.getAppVersionCode()));
        }
        if (StringUtils.hasText(creative.getAppPkg())) {
            deeplinkInfo.setAppBundleId(ByteString.copyFromUtf8(creative.getAppPkg()));
            deeplinkInfo.setFallbackType(2);
        }
        if (StringUtils.hasText(creative.getAppName())) {
            deeplinkInfo.setAppName(ByteString.copyFromUtf8(creative.getAppName()));
        }
        return deeplinkInfo.build();
    }

    private static String extractDomain(String urlString) {
        try {
            // 判断是否包含协议，如果不包含，补充默认协议（http://）
            if (!urlString.startsWith("http://") && !urlString.startsWith("https://")) {
                urlString = "http://" + urlString;
            }

            URL url = new URL(urlString);
            return url.getProtocol() + "://" + url.getHost();
        } catch (MalformedURLException e) {
            // 处理 URL 不合法的情况
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 生成创意唯一id
     *
     * @param creative Creative
     * @return 唯一id
     */
    public static String getCreativeMd5(Creative creative) {
        StringJoiner target = new StringJoiner(",");
        if (StringUtils.hasText(creative.getAppPkg())) {
            target.add(creative.getAppPkg());
            if (StringUtils.hasText(creative.getOppoChannel())) {
                target.add(creative.getOppoChannel());
            }
        } else if (CollectionUtil.isNotEmpty(creative.getImgUrl())) {
            for (String img : creative.getImgUrl()) {
                int finishIndex = !img.contains("?") ? img.length() : img.indexOf("?");
                target.add(img.substring(0, finishIndex));
            }
        }
        return DigestUtils.md5DigestAsHex(target.toString().getBytes(StandardCharsets.UTF_8));
    }


    public static Integer getWinPrice(String ap) throws SignatureException {
        return Double.valueOf(clickCrypto.decodePriceMicros(ap)).intValue();
    }
}
