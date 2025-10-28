package com.dezhong.adx.rtb.controller.zuiyou;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.SlotTypeEnum;
import com.dezhong.adx.rtb.controller.BaseBidAdapter;
import com.dezhong.adx.rtb.controller.zuiyou.enums.*;
import com.dezhong.adx.rtb.controller.zuiyou.protobuf.ZuiyouRtb;
import com.dezhong.adx.rtb.index.impl.ChannelMapIndex;
import com.dezhong.adx.rtb.support.BidConfigure;
import com.dezhong.adx.rtb.util.DoubleClickCrypto;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.security.SignatureException;
import java.util.*;

/**
 * @author Szl
 * @date 2021/12/14 10:58
 */
@Component
public class ZuiYouBidAdapter extends BaseBidAdapter {

    public static DoubleClickCrypto.Price clickCrypto = null;

    static {
        try {
            DoubleClickCrypto.Keys keys = new DoubleClickCrypto.Keys(BidConfigure.zuiyouEKey, BidConfigure.zuiyouIKey);
            clickCrypto = new DoubleClickCrypto.Price(keys);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 将请求参数转换为适配参数
     *
     * @param rtbRequest ZuiyouRtb.RtbRequest rtbRequest
     * @return BidRequest
     */
    BidRequest getBidRequest(ZuiyouRtb.RtbRequest rtbRequest, ChannelMapIndex channelMapIndex) {
        return BidRequest.builder()
                .id(rtbRequest.getRequestId())
                .app(setApp(rtbRequest.getApp()))
                .device(setDevice(rtbRequest.getDevice()))
                .user(setUser(rtbRequest.getUser()))
                .imp(setImp(rtbRequest.getAdslotsList(),channelMapIndex))
                .build();
    }


    private List<Imp> setImp(List<ZuiyouRtb.RtbRequest.Adslot> rtbAdslotList,ChannelMapIndex channelMapIndex) {
        List<Imp> impList = new ArrayList<>();
        for (ZuiyouRtb.RtbRequest.Adslot ad : rtbAdslotList) {
            Integer target = channelMapIndex.get(ad.getTagId());
            if (target == null) {
                continue;
            }
            impList.add(Imp.builder()
                    .id(ad.getImpid())
                    .bidfloor(ad.getPrice())
                    .tagid(target)
                    .build()
            );
        }
        if (CollectionUtil.isEmpty(impList)) {
            return null;
        }
        Collections.shuffle(impList);
        return Collections.singletonList(impList.get(0));
    }

    /**
     * 手动适配 User 实体
     *
     * @param rtbUser ZuiyouRtb.RtbRequest.User
     * @return User
     */
    private User setUser(ZuiyouRtb.RtbRequest.User rtbUser) {
        return User.builder()
                .id(rtbUser.getUid())
                .gender(ZuiYouGenderEnum.match(rtbUser.getGender()))
                .build();
    }


    /**
     * 手动适配 Device 实体
     *
     * @param rtbDevice ZuiyouRtb.RtbRequest.Device
     * @return Device
     */
    private Device setDevice(ZuiyouRtb.RtbRequest.Device rtbDevice) {
        String make = rtbDevice.getMake();
        if (!StringUtils.hasText(make) && (!StringUtils.hasText(rtbDevice.getImei()) || !StringUtils.hasText(rtbDevice.getOaid()))) {
            make = "apple";
        }
        return Device.builder()
                .ua(rtbDevice.getUa())
                .ip(rtbDevice.getIp())
                .make(make)
                .devicetype(ZuiYouDeviceTypeEnum.match(rtbDevice.getDeviceType()))
                .os(ZuiYouOsType.match(rtbDevice.getOsType()))
                .osv(rtbDevice.getOsVersion())
                .connectiontype(ZuiYouConnectionTypeEnum.match(rtbDevice.getConnType()))
                .carrier(ZuiYouCarrierTypeEnum.match(rtbDevice.getCarrier()))
                .mac(rtbDevice.getMac())
                .idfa(rtbDevice.getIdfa())
                .idfamd5(rtbDevice.getIdfaMd5())
                .did(rtbDevice.getImei())
                .didmd5(rtbDevice.getImeiMd5())
                .oaid(rtbDevice.getOaid())
                .dpid(rtbDevice.getAndroidId())
                .geo(setGeo(rtbDevice.getGeo()))
                .h(rtbDevice.getScreenWidth())
                .w(rtbDevice.getScreenHeight())
                .model(rtbDevice.getModel())
                .disk_total(rtbDevice.getDiskTotal())
                .mem_total(rtbDevice.getMemTotal())
                .system_update_sec(rtbDevice.getMbTime())
                .hardware_model(rtbDevice.getDeviceModel())
                .time_zone(rtbDevice.getLocalTzTime())
                .bootmark(rtbDevice.getBootMark())
                .updatemark(rtbDevice.getUpdateMark())
                .build();
    }

    /**
     * 手动适配 Geo 实体
     *
     * @param rtbGeo ZuiyouRtb.RtbRequest.Device.Geo
     * @return Geo
     */
    private Geo setGeo(ZuiyouRtb.RtbRequest.Device.Geo rtbGeo) {
        return Geo.builder()
                .lat((double) rtbGeo.getLatitude())
                .lon((double) rtbGeo.getLongitude())
                .city(rtbGeo.getCity())
                .region(rtbGeo.getProvince())
                .build();
    }

    /**
     * 手动适配 App 实体
     *
     * @param rtbApp ZuiyouRtb.RtbRequest.App rtbApp
     * @return App
     */
    private App setApp(ZuiyouRtb.RtbRequest.App rtbApp) {

        return App.builder()
                .id(rtbApp.getAppid())
                .name(rtbApp.getName())
                .bundle(rtbApp.getPackageName())
                .ver(rtbApp.getVersion())
                .build();
    }

    /* =======================================================================以上为 - 请求封装 - ====================================================================*/

    //\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//

    /* =======================================================================以下为 - 响应封装 - ====================================================================*/

    /**
     * 响应封装
     *
     * @param bidResponse getRtbResponse
     * @return ZuiyouRtb.RtbResponse
     */
    ZuiyouRtb.RtbResponse getRtbResponse(BidResponse bidResponse, ZuiyouRtb.RtbRequest req, Long startTime, BidRequest bidRequest) {
        return ZuiyouRtb.RtbResponse.newBuilder()
                .setResponseId(req.getRequestId())
                .setSiteName("时代")
                .setStatusCode(ZuiyouRtb.RtbResponse.Status.REQ_OK)
                .addAds(resSetAd(bidResponse, req, bidRequest))
                .setProcessingTimeMs(Integer.parseInt(System.currentTimeMillis() - startTime + ""))
                .build();
    }

    /**
     * 手动适配 Ad 实体
     *
     * @param bidResponse resSetAd
     * @return ZuiyouRtb.RtbResponse.Ad
     */
    private ZuiyouRtb.RtbResponse.Ad resSetAd(BidResponse bidResponse, ZuiyouRtb.RtbRequest req, BidRequest bidRequest) {
        return ZuiyouRtb.RtbResponse.Ad.newBuilder()
                .setImpid(bidResponse.getImpid())
                .setCreativeId(bidResponse.getCrid() == null ? getCreativeMd5(bidResponse.getCreative()) : bidResponse.getCrid())
                .setPriceType(ZuiyouRtb.RtbResponse.Ad.PriceType.CPM)
                .setPrice(bidResponse.getRealBidPrice())
                .setMaterial(resSetMaterial(bidResponse.getCreative()))
                .setTemplate(matchTemplate(bidResponse, req))
                .setInteraction(resSetInteraction(bidResponse, req))
                .setTracking(resSetTracking(bidResponse, bidRequest))
                .setWinUrl(macroSubstitution(getTrackerUrlEncode(bidRequest, bidResponse, new Track(EventTypeEnum.WIN, null)), ZuiYouMacroEnum.mappingResult()).get(0))
                .build();
    }

    /**
     * 手动适配 Tracking 实体
     *
     * @param bidResponse resSetTracking
     * @return ZuiyouRtb.RtbResponse.Ad.Tracking
     */
    private ZuiyouRtb.RtbResponse.Ad.Tracking resSetTracking(BidResponse bidResponse, BidRequest bidRequest) {

        Map<EventTypeEnum, List<String>> map = new HashMap<>();
        bidResponse.getTracking().forEach(item -> {
            List<String> callback = getTrackerUrlEncode(bidRequest, bidResponse, item);
            callback = macroSubstitution(callback, ZuiYouMacroEnum.mappingResult());
            map.put(item.getEvent(), callback);
        });

        ZuiyouRtb.RtbResponse.Ad.Tracking.Builder ad = ZuiyouRtb.RtbResponse.Ad.Tracking.newBuilder();

        if (map.get(EventTypeEnum.IMP) != null) {
            ad.addAllImpTracking(map.get(EventTypeEnum.IMP));
        }

        if (map.get(EventTypeEnum.CLICK) != null) {
            ad.addAllClickTracking(map.get(EventTypeEnum.CLICK));
        }

        if (map.get(EventTypeEnum.VIDEO_START) != null) {
            ad.addAllVideoStartTracking(map.get(EventTypeEnum.VIDEO_START));
        }

        if (map.get(EventTypeEnum.VIDEO_END) != null) {
            ad.addAllVideoFinishTracking(map.get(EventTypeEnum.VIDEO_END));
        }

        if (map.get(EventTypeEnum.DP_FAIL) != null) {
            ad.addAllInvokeFailedTracking(map.get(EventTypeEnum.DP_FAIL));
        }

        if (map.get(EventTypeEnum.DP_SUCC) != null) {
            ad.addAllInvokeWaitSuccTracking(map.get(EventTypeEnum.DP_SUCC));
        }
        return ad.build();
    }

    /**
     * 手动适配 Interaction 实体
     *
     * @param bidResponse, req resSetInteraction
     * @return ZuiyouRtb.RtbResponse.Ad.Interaction
     */
    private ZuiyouRtb.RtbResponse.Ad.Interaction resSetInteraction(BidResponse bidResponse, ZuiyouRtb.RtbRequest req) {

        Creative creative = bidResponse.getCreative();

        // 判断是不是下载类广告
        if (StringUtils.hasText(creative.getAppPkg()) &&
                StringUtils.hasText(creative.getAppPublisher()) &&
                StringUtils.hasText(creative.getAppVersionCode()) &&
                StringUtils.hasText(creative.getAppVersionName()) &&
                StringUtils.hasText(creative.getAppPrivacyAgreement()) &&
                StringUtils.hasText(creative.getAppUserRights())) {
            return ZuiyouRtb.RtbResponse.Ad.Interaction.newBuilder()
                    .setDownloadUrl(creative.getClickUrl())
                    .setPkgName(creative.getAppPkg())
//                    .setAppVersion(creative.getAppVersionCode())
//                    .setDeveloperName(creative.getAppPublisher())
//                    .setPermissionUrl(creative.getAppUserRights())
//                    .setPrivacyUrl(creative.getAppPrivacyAgreement())
                    .setInvokeUrl(StringUtils.hasText(creative.getDeeplink()) ? creative.getDeeplink() : "")
                    .setDeveloperName(StringUtils.hasText(creative.getDeveloperName()) ? creative.getDeveloperName() : "")
                    .setAppVersion(StringUtils.hasText(creative.getVer()) ? creative.getVer() : "")
                    .setPermissionUrl(StringUtils.hasText(creative.getPermission_url()) ? creative.getPermission_url() : "")
                    .setPrivacyUrl(StringUtils.hasText(creative.getPrivacyUrl()) ? creative.getPrivacyUrl() : "")
                    .setAppIntroUrl(StringUtils.hasText(creative.getIntroUrl()) ? creative.getIntroUrl() : "")
                    .build();
        }
        return ZuiyouRtb.RtbResponse.Ad.Interaction.newBuilder()
                .setLandingUrl(creative.getClickUrl())
                .setInvokeUrl(StringUtils.hasText(creative.getDeeplink()) ? creative.getDeeplink() : "")
                .build();
    }

    /**
     * 手动适配 吊起类或下载类
     *
     * @param bidResponse BidResponse
     * @param req         ZuiyouRtb.RtbRequest
     * @return ZuiyouRtb.Template
     */
    private ZuiyouRtb.Template matchTemplate(BidResponse bidResponse, ZuiyouRtb.RtbRequest req) {
        Creative creative = bidResponse.getCreative();
        Slot slot = bidResponse.getSlot();
        // 是否是下载类：0-不是，1-是<br />（下载载类型广告即clickurl是否为app直接下载地址）
        int isdown = 0;
        // 是否Deeplink唤起⼴告：0-不是，1-是
        int isdeep = 0;
        // 判断是不是 dp 广告
        if (StringUtils.hasText(creative.getDeeplink())) {
            isdeep = 1;
        }
        // 判断是不是下载类广告
        if (ObjectUtil.isNotEmpty(creative.getAppPkg())) {
            isdown = 1;
        }

        if (SlotTypeEnum.SPLASHSCREEN.getIndex().equals(slot.getSlotTypeId()) && isdeep == 0 && isdown == 0) {
            return ZuiyouRtb.Template.SPLASH_DEFAULT;
        } else if (SlotTypeEnum.SPLASHSCREEN.getIndex().equals(slot.getSlotTypeId()) && isdeep == 1 && isdown == 0) {
            return ZuiyouRtb.Template.SPLASH_OPEN_APP;
        } else if (SlotTypeEnum.SPLASHSCREEN.getIndex().equals(slot.getSlotTypeId()) && isdeep == 0 && isdown == 1 && req.getFeaturesSupport().getEnableSplashDownload().getNumber() == 1) {
            return ZuiyouRtb.Template.SPLASH_DOWNLOAD;
        } else if (SlotTypeEnum.NATIVE.getIndex().equals(slot.getSlotTypeId()) && isdeep == 0 && isdown == 0) {
            return ZuiyouRtb.Template.FEED_DEFAULT;
        } else if (SlotTypeEnum.NATIVE.getIndex().equals(slot.getSlotTypeId()) && isdeep == 0 && isdown == 1) {
            return ZuiyouRtb.Template.FEED_DOWNLOAD;
        } else if (SlotTypeEnum.NATIVE.getIndex().equals(slot.getSlotTypeId()) && isdeep == 1 && isdown == 0) {
            return ZuiyouRtb.Template.FEED_OPEN_APP;
        } else if (SlotTypeEnum.BANNER.getIndex().equals(slot.getSlotTypeId()) && isdeep == 0 && isdown == 0) {
            return ZuiyouRtb.Template.FEED_DEFAULT;
        } else if (SlotTypeEnum.BANNER.getIndex().equals(slot.getSlotTypeId()) && isdeep == 0 && isdown == 1) {
            return ZuiyouRtb.Template.FEED_DOWNLOAD;
        } else if (SlotTypeEnum.BANNER.getIndex().equals(slot.getSlotTypeId()) && isdeep == 1 && isdown == 0) {
            return ZuiyouRtb.Template.FEED_OPEN_APP;
        } else if (SlotTypeEnum.INTERSTITIAL.getIndex().equals(slot.getSlotTypeId()) && isdeep == 0 && isdown == 0) {
            return ZuiyouRtb.Template.FEED_DEFAULT;
        } else if (SlotTypeEnum.INTERSTITIAL.getIndex().equals(slot.getSlotTypeId()) && isdeep == 0 && isdown == 1) {
            return ZuiyouRtb.Template.FEED_DOWNLOAD;
        } else if (SlotTypeEnum.INTERSTITIAL.getIndex().equals(slot.getSlotTypeId()) && isdeep == 1 && isdown == 0) {
            return ZuiyouRtb.Template.FEED_OPEN_APP;
        } else if (SlotTypeEnum.VIDEO.getIndex().equals(slot.getSlotTypeId()) && isdeep == 0 && isdown == 0) {
            return ZuiyouRtb.Template.REWARD_DEFAULT;
        } else if (SlotTypeEnum.VIDEO.getIndex().equals(slot.getSlotTypeId()) && isdeep == 0 && isdown == 1) {
            return ZuiyouRtb.Template.REWARD_DOWNLOAD;
        } else if (SlotTypeEnum.VIDEO.getIndex().equals(slot.getSlotTypeId()) && isdeep == 1 && isdown == 0) {
            return ZuiyouRtb.Template.REWARD_OPEN_APP;
        }
        return null;
    }

    /**
     * 手动适配 素材 实体
     *
     * @param creative resSetMaterial
     * @return ZuiyouRtb.RtbResponse.Ad.Material
     */
    private ZuiyouRtb.RtbResponse.Ad.Material resSetMaterial(Creative creative) {

        return ZuiyouRtb.RtbResponse.Ad.Material.newBuilder()
                .setName(creative.getTitle() == null ? "" : creative.getTitle())
                .setIconUrl(creative.getAppIconUrl() == null ? "" : creative.getAppIconUrl())
                .setVideo(resSetVideo(creative))
                .setImg(resSetImage(creative))
                .setDesc(creative.getTextDesc() == null ? "" : creative.getTextDesc())
                .setButtonText("查看详情")
                .build();
    }

    /**
     * 手动适配 视频 实体
     *
     * @param creative resSetVideo
     * @return ZuiyouRtb.RtbResponse.Ad.Material.Video
     */
    private ZuiyouRtb.RtbResponse.Ad.Material.Video resSetVideo(Creative creative) {

        if (StringUtils.hasText(creative.getVideoUrl())) {
            return ZuiyouRtb.RtbResponse.Ad.Material.Video.newBuilder()
                    .setVideoUrl(creative.getVideoUrl())
                    .setCoverUrl(creative.getImgUrl().get(0))
                    .setHeight(ObjectUtil.isNotEmpty(creative.getVideoHeight())?creative.getVideoHeight():0)
                    .setWidth(ObjectUtil.isNotEmpty(creative.getVideoWidth())?creative.getVideoWidth():0)
                    .setDur(ObjectUtil.isNotEmpty(creative.getDuration())?creative.getDuration():0)
                    .build();
        }

        return ZuiyouRtb.RtbResponse.Ad.Material.Video.newBuilder().build();
    }

    /**
     * 手动适配 图片 实体
     *
     * @param creative resSetImage
     * @return ZuiyouRtb.RtbResponse.Ad.Material.Image
     */
    private ZuiyouRtb.RtbResponse.Ad.Material.Image resSetImage(Creative creative) {
        String coverUrl = "";
        if (creative.getImgUrl().size() > 0) {
            coverUrl = creative.getImgUrl().get(0);
        }

        return ZuiyouRtb.RtbResponse.Ad.Material.Image.newBuilder()
                .setCoverUrl(coverUrl)
                .addAllImgUrls(creative.getImgUrl())
                .setHeight(creative.getHeight() == null ? 0 : creative.getHeight())
                .setWidth(creative.getWidth() == null ? 0 : creative.getWidth())
                .build();
    }

    public static Integer getWinPrice(String ap) throws SignatureException {
        return Integer.parseInt(String.valueOf(clickCrypto.decodePriceMicros(ap)));
    }
}
