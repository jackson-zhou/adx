package com.dezhong.adx.rtb.manager.youliangda;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.youliangda.enums.*;
import com.dezhong.adx.rtb.manager.youliangda.req.YouLiangDaReq;
import com.dezhong.adx.rtb.manager.youliangda.req.bean.*;
import com.dezhong.adx.rtb.manager.youliangda.res.YouLiangDaRes;
import com.dezhong.adx.rtb.manager.youliangda.res.bean.YouLiangDaAdRes;
import com.dezhong.adx.rtb.manager.youliangda.res.bean.YouLiangDaVideoRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.*;

@Component
public class YouLiangDaParamAdapter extends BasicParamAdapter<YouLiangDaReq, YouLiangDaRes> {
    public YouLiangDaParamAdapter() {
        mappingResult = YouLiangDaMacroTypeEnum.mappingResult();
    }

    @Override
    public YouLiangDaReq getRequest(BidRequest bidRequest, Slot slot) {
        YouLiangDaReq youLiangDaReq = YouLiangDaReq.builder()
                .version("20221111")
                .app(setApp(bidRequest.getApp(), slot))
                .device(setDevice(bidRequest.getDevice()))
                .network(setNetwork(bidRequest.getDevice()))
                .gps(setGps(bidRequest.getDevice().getGeo()))
                .timeOut(350)
                .build();

        for (Imp imp : bidRequest.getImp()) {
            youLiangDaReq.setAdArea(setAdArea(slot, imp));

            // 如果是竞价
            if ((imp.getBidfloor() != 0 || imp.getRofit() != 0) && !slot.getIsTest()) {
                youLiangDaReq.setBidding(YouLiangDaBiddingReq.builder()
                        .biddingType(1)
                        .price(imp.getBidfloor().doubleValue() + imp.getRofit().doubleValue() + 1)
                        .build());
            }

            youLiangDaReq.setBidfloor(imp.getBidfloor());
            youLiangDaReq.setRofit(imp.getRofit());
            youLiangDaReq.setImpid(imp.getId());
            youLiangDaReq.setTagid(imp.getTagid());
            return youLiangDaReq;
        }
        return null;
    }

    private YouLiangDaAdAreaReq setAdArea(Slot slot, Imp imp) {
        if (ObjectUtil.isNotEmpty(slot) && ObjectUtil.isNotEmpty(imp)) {
            return YouLiangDaAdAreaReq.builder()
                    .slotId(slot.getDspSlotCode())
                    .height(imp.getH())
                    .width(imp.getW())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 gps实体
     *
     * @param geo Geo
     * @return YouLiangDaGpsReq
     */
    private YouLiangDaGpsReq setGps(Geo geo) {
        if (ObjectUtil.isNotEmpty(geo)) {
            return YouLiangDaGpsReq.builder()
                    .longitude(geo.getLon() != null ? geo.getLon().toString() : "0.00")
                    .latitude(geo.getLat() != null ? geo.getLat().toString() : "0.00")
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 network实体
     *
     * @param device Device
     * @return YouLiangDaNetworkReq
     */
    private YouLiangDaNetworkReq setNetwork(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return YouLiangDaNetworkReq.builder()
                    .userAgent(device.getUa())
                    .ip(device.getIp())
                    .carrier(YouLiangDaCarrierTypeReqEnum.match(device.getCarrier()))
                    .network(YouLiangDaConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 设备实体
     *
     * @param device Device
     * @return YouLiangDaDeviceReq
     */
    private YouLiangDaDeviceReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            YouLiangDaDeviceReq daDeviceReq = YouLiangDaDeviceReq.builder()
                    .osVersion(device.getOsv())
                    .brand(device.getMake())
                    .model(device.getModel())
                    .oaid(device.getOaid())
                    .imsi(device.getImsi())
                    .deviceType(YouLiangDaDeviceTypeEnum.match(device.getDevicetype()))
                    .androidId(device.getDpid())
                    .androidIdMd5(device.getDpidmd5())
                    .mac(StringUtils.hasText(device.getMac()) ? device.getMac() : "0:0:0:0:0")
                    .macMd5(StringUtils.hasText(device.getMac()) ? DigestUtils.md5DigestAsHex(device.getMac().getBytes(StandardCharsets.UTF_8)) : "")
                    .idfv(device.getIdfv())
                    .openUDID(device.getOpenudid())
                    .isDeepLink(1)
                    .screenHeight(device.getH())
                    .screenWidth(device.getH())
                    .dpi(device.getDip())
                    .orientation(YouLiangDaOrientationEnum.match(device.getOrientation()))
                    .ssid(StringUtils.hasText(device.getSsid()) ? device.getSsid() : "")
                    .wifiMac(StringUtils.hasText(device.getMac()) ? device.getMac() : "")
                    .romVersion(StringUtils.hasText(device.getRomv()) ? device.getRomv() : "")
                    .sysCompilationTime(StringUtils.hasText(device.getSyst()) ? device.getSyst() : "")
                    .dst(StringUtils.hasText(device.getDevice_start_sec()) ? (int) (Long.parseLong(device.getDevice_start_sec()) / 1000) : 0)
                    .dnm(StringUtils.hasText(device.getDevice_name_md5()) ? device.getDevice_name_md5() : "")
                    .dms(ObjectUtil.isNotEmpty(device.getMem_total()) ? device.getMem_total().intValue() : 0)
                    .dhd(ObjectUtil.isNotEmpty(device.getDisk_total()) ? device.getDisk_total().intValue() : 0)
                    .tz(StringUtils.hasText(device.getTime_zone()) ? device.getTime_zone() : "")
                    .bootMark(device.getBootmark())
                    .updateMark(device.getUpdatemark())
                    .build();

            // 0：android 1：iOS
            Integer os = YouLiangDaOsTypeEnum.match(device.getOs());
            daDeviceReq.setOsType(os);
            if (os.equals(0)){
                daDeviceReq.setDeviceId(device.getDid());
                daDeviceReq.setDeviceIdMd5(device.getDidmd5());
            }else if (os.equals(1)){
                daDeviceReq.setDeviceId(device.getIdfa());
                daDeviceReq.setDeviceIdMd5(device.getIdfamd5());
            }
            return daDeviceReq;
        }
        return null;
    }

    /**
     * 手动设置 app实体
     *
     * @param app  App
     * @param slot Slot
     * @return YouLiangDaAppReq
     */
    private YouLiangDaAppReq setApp(App app, Slot slot) {
        if (ObjectUtil.isNotEmpty(app)) {
            return YouLiangDaAppReq.builder()
                    .appId(slot.getDspSlotExt())
                    .appName(app.getName())
                    .packageName(app.getBundle())
                    .versionName(app.getVer())
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(YouLiangDaReq req, YouLiangDaRes res, BidRequest bidRequest, Slot slot) {
        YouLiangDaAdRes ad = res.getAds().get(0);
        List<Track> tracking = new ArrayList<>();
        //封装图片集合
        List<String> imgs = new ArrayList<>();
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(req.getImpid())
                .tagid(req.getTagid())
                .slot(slot)
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .basePrice(ObjectUtil.isNotEmpty(ad.getPrice()) ? ad.getPrice().intValue() : 0)
                .build();

        Map<String, List<String>> trackMap = new HashMap<>();
        ad.getTrackList().forEach(track -> {
            trackMap.put(track.getTrackType(), track.getUrls());
        });

        Creative creative = Creative.builder()
                .title(ad.getTitle())
                .textDesc(ad.getDesc())
                .clickUrl(ad.getLdpUrl())
                .deeplink(ad.getDeepLink())
                .appName(ad.getAppName())
                .appPkg(ad.getPackageName())
                .build();

        tracking.add(macroSubstitution(EventTypeEnum.IMP, trackMap.get("show"), YouLiangDaMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, trackMap.get("click"), YouLiangDaMacroTypeEnum.mappingResult()));

        //判断是否下载
        if (ad.getMaterialType() == 1){
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, trackMap.get("downloadBegin"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, trackMap.get("downloadFinish"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, trackMap.get("installBegin"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, trackMap.get("installFinish"), YouLiangDaMacroTypeEnum.mappingResult()));
        }

        if (StringUtils.hasText(creative.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, trackMap.get("dplSuccess"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, trackMap.get("dplFail"), YouLiangDaMacroTypeEnum.mappingResult()));
        }

        if (CollectionUtil.isNotEmpty(ad.getImages())) {
            imgs.addAll(ad.getImages());
        } else if (ObjectUtil.isNotEmpty(ad.getVideo())) {
            YouLiangDaVideoRes videoRes = ad.getVideo();
            creative.setVideoUrl(videoRes.getUrl());
            creative.setDuration(ObjectUtil.isNotEmpty(videoRes.getDuration()) ? videoRes.getDuration().intValue() : 0);
            creative.setVideoSize(ObjectUtil.isNotEmpty(videoRes.getSize()) ? videoRes.getSize().longValue() : 0);
            creative.setVideoHeight(videoRes.getHeight());
            creative.setVideoWidth(videoRes.getWidth());
            imgs.addAll(videoRes.getCoverImages());
            creative.setTitle(videoRes.getEndTitle());
            creative.setTextDesc(videoRes.getEndDesc());

            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, trackMap.get("videoBegin"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, trackMap.get("videoQuarter"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, trackMap.get("videoHalf"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, trackMap.get("videoFinish"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, trackMap.get("videoSkip"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, trackMap.get("videoFull"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNFULL, trackMap.get("videoUnFull"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_SUCCESS, trackMap.get("videoLoaded"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_FAIL, trackMap.get("videoLoadFail"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, trackMap.get("videoMute"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, trackMap.get("videoUnMute"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, trackMap.get("videoPause"), YouLiangDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, trackMap.get("videoContinue"), YouLiangDaMacroTypeEnum.mappingResult()));
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
