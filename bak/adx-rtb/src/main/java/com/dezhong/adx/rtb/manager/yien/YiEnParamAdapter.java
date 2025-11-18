package com.dezhong.adx.rtb.manager.yien;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.yien.enums.*;
import com.dezhong.adx.rtb.manager.yien.req.YiEnReq;
import com.dezhong.adx.rtb.manager.yien.req.bean.YiEnAdSlotReq;
import com.dezhong.adx.rtb.manager.yien.req.bean.YiEnAppReq;
import com.dezhong.adx.rtb.manager.yien.req.bean.YiEnDeviceReq;
import com.dezhong.adx.rtb.manager.yien.res.YiEnRes;
import com.dezhong.adx.rtb.manager.yien.res.bean.YiEnAdRes;
import com.dezhong.adx.rtb.manager.yien.res.bean.YiEnVideoRes;
import com.dezhong.adx.rtb.manager.youxuan.YouXuanConfig;
import com.dezhong.adx.rtb.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.*;

/**
 * @author Szl Create on 2022/10/04 12:58
 */
@Slf4j
@Component
public class YiEnParamAdapter extends BasicParamAdapter<YiEnReq, YiEnRes> {

    public YiEnParamAdapter() {
        mappingResult = YiEnMacroTypeEnum.mappingResult();
    }

    @Override
    public YiEnReq getRequest(BidRequest bidRequest, Slot slot) {
        YiEnReq yiEnReq = YiEnReq.builder()
                .requestId(getBidId())
                .apiVersion("2.3")
                .userAgent(ObjectUtil.isNotEmpty(bidRequest) ? ObjectUtil.isNotEmpty(bidRequest.getDevice()) ? bidRequest.getDevice().getUa() : "" : "")
                .ip(ObjectUtil.isNotEmpty(bidRequest) ? ObjectUtil.isNotEmpty(bidRequest.getDevice()) ? bidRequest.getDevice().getIp() : "" : "")
                .appInfoParam(setApp(bidRequest.getApp(), ObjectUtil.isNotEmpty(bidRequest.getDevice()) ? bidRequest.getDevice().getGeo() : null, slot))
                .deviceInfoParam(setDevice(bidRequest.getDevice()))
                .build();
        for (Imp imp : bidRequest.getImp()) {
            YiEnConfig config = JSON.parseObject(slot.getDspSlotExt(), YiEnConfig.class);

            yiEnReq.setBidfloor(imp.getBidfloor());
            yiEnReq.setRofit(imp.getRofit());
            yiEnReq.setImpid(imp.getId());
            yiEnReq.setTagid(imp.getTagid());

            yiEnReq.setAdSlotInfoParam(YiEnAdSlotReq.builder()
                    .position(YiEnMatchObject.position(slot.getSlotTypeId()))
                    .adType(YiEnMatchObject.adSlotType(slot.getSlotTypeId()))
                    .height(ObjectUtil.isNotEmpty(config) ? config.getHeight() : 0)
                    .width(ObjectUtil.isNotEmpty(config) ? config.getWidth() : 0)
                    .build());

            return yiEnReq;
        }
        return null;
    }

    /**
     * 手动设置 app实体
     *
     * @param app App
     * @param geo Geo
     * @return YiEnAppReq
     */
    private YiEnAppReq setApp(App app, Geo geo, Slot slot) {
        if (ObjectUtil.isNotEmpty(app) && ObjectUtil.isNotEmpty(slot)) {
            return YiEnAppReq.builder()
                    .appId(slot.getDspSlotCode())
                    .appName(app.getName())
                    .packageName(app.getName())
                    .version(app.getVer())
                    .latitude(geo != null ? geo.getLat() != null ? geo.getLat().toString() : "0.00" : "0.00")
                    .longitude(geo != null ? geo.getLon() != null ? geo.getLon().toString() : "0.00" : "0.00")
                    .storeUrl(app.getStoreurl())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 设备实体
     *
     * @param device Device
     * @return YiEnDeviceReq
     */
    private YiEnDeviceReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return YiEnDeviceReq.builder()
                    .deviceId(StringUtils.hasText(device.getDpid()) ? device.getDpid() : StringUtils.hasText(device.getIdfa()) ? device.getIdfa() : "")
                    .imei(device.getDid())
                    .imeiMd5(device.getDidmd5())
                    .oaid(device.getOaid())
                    .ssid(device.getSsid())
                    .wifiMac(device.getMac())
                    .mac(device.getMac())
                    .imsi(device.getImsi())
                    .deviceType(YiEnDeviceTypeEnum.match(device.getDevicetype()))
                    .os(YiEnOsTypeEnum.match(device.getOs()))
                    .osVersion(device.getOsv())
                    .vendor(device.getMake())
                    .model(device.getModel())
                    .language("中文")
                    .connType(YiEnConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .operatorType(YiEnCarrierTypeReqEnum.match(device.getCarrier()))
                    .screenHeight(device.getH())
                    .screenWidth(device.getW())
                    .orientation(YiEnOrientationEnum.match(device.getOrientation()))
                    .dpi(ObjectUtil.isNotEmpty(device.getDip()) ? device.getDip().floatValue() : 0.0F)
                    .romVersion(device.getRomv())
                    .sysComplingTime(device.getSyst())
                    .diskSize(ObjectUtils.isNotEmpty(device.getDisk_total()) ? Math.toIntExact(device.getDisk_total() / 1024 / 1024 / 1024) : 0)
                    .memorySize(ObjectUtils.isNotEmpty(device.getMem_total()) ? Math.toIntExact(device.getMem_total() / 1024 / 1024 / 1024) : 0)
                    .cpuNumber(device.getCpu_num())
                    .caid(device.getCaid())
                    .bootMark(device.getBootmark())
                    .updateMark(device.getUpdatemark())
                    .hmsVersion(device.getHmscore())
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(YiEnReq req, YiEnRes res, BidRequest bidRequest, Slot slot) {
        YiEnAdRes ad = res.getData().getAds();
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
                .build();

        Creative creative = Creative.builder()
                .clickUrl(ad.getClickAdUrl())
                .deeplink(ad.getDeeplink())
                .title(ad.getTitle())
                .textDesc(ad.getDescriptions())
                .appName(ad.getAppName())
                .appPkg(ad.getPackageName())
                .build();

        Map<String, List<String>> trackMap = new HashMap<>();
        if (CollectionUtil.isNotEmpty(ad.getTracks())) {
            ad.getTracks().forEach(track -> trackMap.put(YiEnMatchObject.matchTrack(track.getType()), track.getUrls()));
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP, trackMap.get("IMP"), YiEnMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, trackMap.get("CLICK"), YiEnMacroTypeEnum.mappingResult()));

        //判断是否唤起
        if (StringUtils.hasText(creative.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, trackMap.get("DP_SUCC"), YiEnMacroTypeEnum.mappingResult()));
        }


        //判断是否下载类
        if (CollectionUtil.isNotEmpty(trackMap.get("DOWN_START"))) {
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, trackMap.get("DOWN_START"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, trackMap.get("DOWN_END"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, trackMap.get("INSTALL_START"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, trackMap.get("INSTALL_END"), YiEnMacroTypeEnum.mappingResult()));
        }

        //判断是否视频类
        if (CollectionUtil.isNotEmpty(trackMap.get("VIDEO_START"))) {
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, trackMap.get("VIDEO_START"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, trackMap.get("VIDEO_ONE_QUARTER"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, trackMap.get("VIDEO_HALF"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, trackMap.get("VIDEO_THREE_QUARTER"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, trackMap.get("VIDEO_END"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, trackMap.get("VIDEO_SKIP"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, trackMap.get("VIDEO_FULL"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNFULL, trackMap.get("VIDEO_UNFULL"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_SUCCESS, trackMap.get("VIDEO_LOAD_SUCCESS"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_FAIL, trackMap.get("VIDEO_LOAD_FAIL"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, trackMap.get("VIDEO_MUTE"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, trackMap.get("VIDEO_UNMUTE"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, trackMap.get("VIDEO_PAUSE"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, trackMap.get("VIDEO_REPLAY"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLICK, trackMap.get("VIDEO_CLICK"), YiEnMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, trackMap.get("VIDEO_CLOSE"), YiEnMacroTypeEnum.mappingResult()));

        }


        if (CollectionUtil.isNotEmpty(ad.getImageSrcs())) {
            imgs.addAll(ad.getImageSrcs());
        } else if (ObjectUtil.isNotEmpty(ad.getVideo())) {
            YiEnVideoRes video = ad.getVideo();
            creative.setVideoUrl(video.getVideoUrl());
            creative.setDuration(video.getVideoDuration());
            creative.setVideoSize(ObjectUtil.isNotEmpty(video.getSize()) ? video.getSize().longValue() : 0);
            creative.setVideoHeight(video.getVideoHeight());
            creative.setVideoWidth(video.getVideoWidth());
            imgs.addAll(CollectionUtil.isNotEmpty(video.getCoverImgUrl()) ? video.getCoverImgUrl() : new ArrayList<>());
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
