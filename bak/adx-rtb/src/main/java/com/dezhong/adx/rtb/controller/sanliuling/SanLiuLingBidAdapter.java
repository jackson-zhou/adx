package com.dezhong.adx.rtb.controller.sanliuling;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.controller.BaseBidAdapter;
import com.dezhong.adx.rtb.controller.fanwei.enums.FanWeiMacroEnum;
import com.dezhong.adx.rtb.controller.sanliuling.enums.SanLiuLingMacroEnum;
import com.dezhong.adx.rtb.controller.sanliuling.enums.SanLiuLingMatchObject;
import com.dezhong.adx.rtb.controller.sanliuling.req.SanLiuLingReq;
import com.dezhong.adx.rtb.controller.sanliuling.req.bean.SanLiuLingAppReq;
import com.dezhong.adx.rtb.controller.sanliuling.req.bean.SanLiuLingDeviceReq;
import com.dezhong.adx.rtb.controller.sanliuling.req.bean.SanLiuLingGeoReq;
import com.dezhong.adx.rtb.controller.sanliuling.req.bean.SanLiuLingImpReq;
import com.dezhong.adx.rtb.controller.sanliuling.res.SanLiuLingRes;
import com.dezhong.adx.rtb.controller.sanliuling.res.bean.*;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * @author by szl on 2023/12/5 10:37.
 */
@Component
public class SanLiuLingBidAdapter extends BaseBidAdapter {
    public static BidRequest getBidRequest(SanLiuLingReq req, Map<String, Integer> mapSlotId) {
        BidRequest bidRequest = new BidRequest();
        bidRequest.setId(req.getRequestId());
        setImp(req, bidRequest, mapSlotId);
        setDevice(req, bidRequest);
        bidRequest.setTest(1);
        return bidRequest;
    }

    /**
     * 手动设置 device 实体
     *
     * @param req        SanLiuLingReq
     * @param bidRequest BidRequest
     */
    private static void setDevice(SanLiuLingReq req, BidRequest bidRequest) {
        SanLiuLingDeviceReq deviceReq = req.getDevice();
        bidRequest.setDevice(Device.builder()
                .connectiontype(SanLiuLingMatchObject.matchConnectionType(deviceReq.getDeviceType()))
                .devicetype(SanLiuLingMatchObject.matchDeviceType(deviceReq.getDeviceType()))
                .did(deviceReq.getImei())
                .didmd5(deviceReq.getImeiMd5())
                .idfa(deviceReq.getIdfa())
                .idfamd5(deviceReq.getIdfaMd5())
                .dpid(deviceReq.getAndroidId())
                .dpidmd5(deviceReq.getAndroidIdMd5())
                .oaid(deviceReq.getOaid())
                .oaidmd5(deviceReq.getOaidMd5())
                .make(deviceReq.getBrand())
                .model(deviceReq.getModel())
                .os(SanLiuLingMatchObject.matchOsType(deviceReq.getOs()))
                .osv(deviceReq.getOsVersion())
                .osl(matchOsl(deviceReq.getOsVersion()))
                .carrier(SanLiuLingMatchObject.matchCarrierType(deviceReq.getCarrier()))
                .mac(deviceReq.getMac())
                .macmd5(deviceReq.getMacMd5())
                .ip(deviceReq.getIp())
                .ua(deviceReq.getUserAgent())
                .geo(Geo.builder()
                        .lat(ObjectUtil.isNotEmpty(deviceReq.getGeo()) ? ObjectUtil.isNotEmpty(deviceReq.getGeo().getLatitude()) ? deviceReq.getGeo().getLatitude() : 0 : 0)
                        .lon(ObjectUtil.isNotEmpty(deviceReq.getGeo()) ? ObjectUtil.isNotEmpty(deviceReq.getGeo().getLongitude()) ? deviceReq.getGeo().getLongitude() : 0 : 0)
                        .build())
                .w(deviceReq.getScreenWidth())
                .h(deviceReq.getScreenHeight())
                .bootmark(deviceReq.getBoot_mark())
                .updatemark(deviceReq.getUpdate_mark())
                .build());
    }

    /**
     * 手动设置 imp 实体
     *
     * @param req        SanLiuLingReq
     * @param bidRequest BidRequest
     * @param mapSlotId  Map<String, Integer>
     */
    private static void setImp(SanLiuLingReq req, BidRequest bidRequest, Map<String, Integer> mapSlotId) {
        SanLiuLingImpReq rtbImp = req.getImps().get(0);
        Integer tagId = mapSlotId.get(req.getRequestId().substring(0, 12));
        if (ObjectUtil.isEmpty(tagId)) {
            return;
        }

        bidRequest.setImp(Collections.singletonList(Imp.builder()
                .tagid(tagId)
                .id(req.getRequestId())
                .bidfloor(ObjectUtil.isNotEmpty(rtbImp.getBidfloor()) ? rtbImp.getBidfloor().intValue() : null)
                .build()));

        setApp(req, bidRequest, String.valueOf(mapSlotId));
    }

    /**
     * 手动设置 app 实体
     *
     * @param req        SanLiuLingReq
     * @param bidRequest BidRequest
     * @param appId      String
     */
    private static void setApp(SanLiuLingReq req, BidRequest bidRequest, String appId) {
        SanLiuLingAppReq appReq = req.getApp();
        bidRequest.setApp(App.builder()
                .id(appId.substring(0, 5))
                .name(appReq.getAppName())
                .bundle(appReq.getPkgName())
                .ver(appReq.getVersion())
                .build());
    }

    public static SanLiuLingDataRes getBidRes(BidRequest bidRequest, BidResponse bidResponse, SanLiuLingReq req, SanLiuLingRes res) {
        return SanLiuLingDataRes.builder()
                .requestId(req.getRequestId())
                .ts(System.currentTimeMillis())
                .groups(Collections.singletonList(getGroup(bidRequest, bidResponse, req, res)))
                .build();
    }

    private static SanLiuLingGroupRes getGroup(BidRequest bidRequest, BidResponse bidResponse, SanLiuLingReq req, SanLiuLingRes res) {
        return SanLiuLingGroupRes.builder()
                .impId(req.getImps().get(0).getId())
                .ads(Collections.singletonList(getAds(bidRequest, bidResponse, req, res)))
                .build();
    }

    private static SanLiuLingAdRes getAds(BidRequest bidRequest, BidResponse bidResponse, SanLiuLingReq req, SanLiuLingRes res) {
        Creative creative = bidResponse.getCreative();
        SanLiuLingAdRes adRes = SanLiuLingAdRes.builder()
                .id(req.getImps().get(0).getId())
                .price(ObjectUtil.isNotEmpty(bidResponse.getRealBidPrice()) ? bidResponse.getRealBidPrice().doubleValue() : null)
                .creativeId(getCreativeMd5(creative))
                .title(creative.getTitle())
                .desc(creative.getTextDesc())
                .link(creative.getClickUrl())
                .adWidth(creative.getWidth())
                .adHeight(creative.getHeight())
                .adType(SanLiuLingMatchObject.matchAdType(bidResponse.getSlot().getDspSlotTypeId()))
                .downloadAd(StringUtils.hasText(creative.getAppPkg()) ? 1 : 0)
                .build();

        SanLiuLingAppRes appRes = SanLiuLingAppRes.builder()
                .pkgName(creative.getAppPkg())
                .name(creative.getAppName())
                .downUrl(creative.getAppDownUrl())
                .deepLink(creative.getDeeplink())
                .build();

        List<SanLiuLingEventTrackRes> appEvent = new ArrayList<>();
        List<SanLiuLingEventTrackRes> videoEvent = new ArrayList<>();
        bidResponse.getTracking().forEach(item -> {
            List<String> callback = getTrackerUrlEncode(bidRequest, bidResponse, item);
            callback = macroSubstitution(callback, SanLiuLingMacroEnum.mappingResult());
            // @formatter:off
            switch (item.getEvent()) {
                case IMP:
                    adRes.setImpTrackUrls(callback);
                    break;
                case CLICK:
                    adRes.setClickTrackUrls(callback);
                    break;
                case DOWN_START:
                    appRes.setDsUrls(callback);
                    break;
                case DOWN_END:
                    appRes.setDfUrls(callback);
                    break;
                case INSTALL_START:
                    appRes.setSsUrls(callback);
                    break;
                case INSTALL_END:
                    appRes.setSfUrls(callback);
                    break;
                case VIDEO_START:
                    videoEvent.add(SanLiuLingEventTrackRes.builder().eventType(1).eventTrackUrls(callback).build());
                    break;
                case VIDEO_ONE_QUARTER:
                    videoEvent.add(SanLiuLingEventTrackRes.builder().eventType(2).eventTrackUrls(callback).build());
                    break;
                case VIDEO_HALF:
                    videoEvent.add(SanLiuLingEventTrackRes.builder().eventType(3).eventTrackUrls(callback).build());
                    break;
                case VIDEO_THREE_QUARTER:
                    videoEvent.add(SanLiuLingEventTrackRes.builder().eventType(4).eventTrackUrls(callback).build());
                    break;
                case VIDEO_END:
                    videoEvent.add(SanLiuLingEventTrackRes.builder().eventType(5).eventTrackUrls(callback).build());
                    break;
                case VIDEO_MUTE:
                    videoEvent.add(SanLiuLingEventTrackRes.builder().eventType(6).eventTrackUrls(callback).build());
                    break;
                case VIDEO_FULL:
                    videoEvent.add(SanLiuLingEventTrackRes.builder().eventType(7).eventTrackUrls(callback).build());
                    break;
                case VIDEO_SKIP:
                    videoEvent.add(SanLiuLingEventTrackRes.builder().eventType(8).eventTrackUrls(callback).build());
                    break;
                case VIDEO_CLOSE:
                    videoEvent.add(SanLiuLingEventTrackRes.builder().eventType(9).eventTrackUrls(callback).build());
                    break;
                case VIDEO_LOAD_SUCCESS:
                    videoEvent.add(SanLiuLingEventTrackRes.builder().eventType(10).eventTrackUrls(callback).build());
                    break;
                case DP_SUCC:
                    appEvent.add(SanLiuLingEventTrackRes.builder().eventType(13).eventTrackUrls(callback).build());
                    break;
                case DP_FAIL:
                    appEvent.add(SanLiuLingEventTrackRes.builder().eventType(14).eventTrackUrls(callback).build());
                    break;
                case VIDEO_LOAD_FAIL:
                    videoEvent.add(SanLiuLingEventTrackRes.builder().eventType(15).eventTrackUrls(callback).build());
                    break;
                case VIDEO_UNMUTE:
                    videoEvent.add(SanLiuLingEventTrackRes.builder().eventType(16).eventTrackUrls(callback).build());
                    break;
                case VIDEO_PAUSE:
                    videoEvent.add(SanLiuLingEventTrackRes.builder().eventType(17).eventTrackUrls(callback).build());
                    break;
                case VIDEO_REPLAY:
                    videoEvent.add(SanLiuLingEventTrackRes.builder().eventType(18).eventTrackUrls(callback).build());
                    break;
                case VIDEO_UNFULL:
                    videoEvent.add(SanLiuLingEventTrackRes.builder().eventType(19).eventTrackUrls(callback).build());
                    break;
            }
        });

        appRes.setEventTracks(appEvent);
        adRes.setAppInfo(appRes);

        if (CollectionUtil.isNotEmpty(creative.getImgUrl())) {
            List<SanLiuLingImageRes> imageRes = new ArrayList<>();
            creative.getImgUrl().forEach(url -> imageRes.add(SanLiuLingImageRes.builder()
                    .url(url)
                    .width(ObjectUtil.isNotEmpty(creative.getWidth()) ? creative.getWidth().doubleValue() : null)
                    .height(ObjectUtil.isNotEmpty(creative.getHeight()) ? creative.getHeight().doubleValue() : null)
                    .build()));
            adRes.setImgs(imageRes);
        }

        if (StringUtils.hasText(creative.getVideoUrl())) {
            adRes.setVideo(SanLiuLingVideoRes.builder()
                    .duration(creative.getDuration())
                    .width(creative.getVideoWidth())
                    .height(creative.getVideoHeight())
                    .videoUrl(creative.getVideoUrl())
                    .eventTracks(videoEvent)
                    .build());
        }

        return adRes;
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

    public static Integer getWinPrice(String ap) throws Exception {
        return Double.valueOf(decrypt(ap, "6213FC1A2C51C632")).intValue();
    }

    private static String encrypt(byte[] sSrc, String sKey) throws Exception {
        if (sKey == null || sSrc == null) {
            return null;
        }
        return byte2hex(encryptByte(sSrc, sKey)).toLowerCase();
    }

    // 加密
    public static String encrypt(String sSrc, String sKey) throws Exception {
        if (sKey == null || sSrc == null) {
            return null;
        }
        return encrypt(sSrc.getBytes(), sKey);
    }

    private static byte[] encryptByte(byte[] sSrc, String sKey) throws Exception {
        if (sKey == null || sSrc == null) {
            return null;
        }
        // 判断Key是否为16位
        if (sKey.length() != 16) {
            return null;
        }
        byte[] raw = sKey.getBytes();
        SecretKeySpec skeySpec = new SecretKeySpec(raw, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        IvParameterSpec iv = new IvParameterSpec(sKey.getBytes());
        cipher.init(Cipher.ENCRYPT_MODE, skeySpec, iv);
        return cipher.doFinal(sSrc);
    }

    private static String decrypt(byte[] sSrc, String sKey) throws Exception {
        if (sKey == null || sSrc == null) {
            return null;
        }
        return new String(decryptByte(sSrc, sKey));
    }

    private static byte[] decryptByte(byte[] sSrc, String sKey) throws Exception {
        try {
            // 判断Key是否正确
            if (sKey == null || sSrc == null) {
                return null;
            }
            // 判断Key是否为16位
            if (sKey.length() != 16) {
                return null;
            }
            byte[] raw = sKey.getBytes();// "ASCII"
            SecretKeySpec skeySpec = new SecretKeySpec(raw, "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            IvParameterSpec iv = new IvParameterSpec(sKey.getBytes());
            cipher.init(Cipher.DECRYPT_MODE, skeySpec, iv);
            try {
                return cipher.doFinal(sSrc);
            } catch (Exception e) {
                return null;
            }
        } catch (Exception ex) {
            return null;
        }
    }

    // 解密
    public static String decrypt(String sSrc, String sKey) throws Exception {
        if (sKey == null || sSrc == null) {
            return null;
        }
        return decrypt(hex2byte(sSrc), sKey);
    }

    private static byte[] hex2byte(String strhex) {
        if (strhex == null) {
            return null;
        }
        int l = strhex.length();
        if (l % 2 == 1) {
            return null;
        }
        byte[] b = new byte[l / 2];
        for (int i = 0; i != l / 2; i++) {
            b[i] = (byte) Integer.parseInt(strhex.substring(i * 2, i * 2 + 2), 16);
        }
        return b;
    }

    private static String byte2hex(byte[] b) {
        String hs = "";
        String stmp = "";
        for (int n = 0; n < b.length; n++) {
            stmp = (java.lang.Integer.toHexString(b[n] & 0XFF));
            if (stmp.length() == 1) {
                hs = hs + "0" + stmp;
            } else {
                hs = hs + stmp;
            }
        }
        return hs.toUpperCase();
    }
}
