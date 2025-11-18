package com.dezhong.adx.rtb.manager.zhongmeng;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.zhongmeng.enums.*;
import com.dezhong.adx.rtb.manager.zhongmeng.req.ZhongMengReq;
import com.dezhong.adx.rtb.manager.zhongmeng.req.bean.ZhongMengAdSlotInfoReq;
import com.dezhong.adx.rtb.manager.zhongmeng.req.bean.ZhongMengMobileInfoReq;
import com.dezhong.adx.rtb.manager.zhongmeng.req.bean.ZhongMengNetWorkInfoReq;
import com.dezhong.adx.rtb.manager.zhongmeng.req.bean.ZhongMengReqInfoReq;
import com.dezhong.adx.rtb.manager.zhongmeng.res.ZhongMengRes;
import com.dezhong.adx.rtb.manager.zhongmeng.res.bean.ZhongMengAdMaterialMetaRes;
import com.dezhong.adx.rtb.manager.zhongmeng.res.bean.ZhongMengAdTrackingRes;
import com.dezhong.adx.rtb.manager.zhongmeng.res.bean.ZhongMengMultiAdItemRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.*;

/**
 * @author by szl on 2023/11/27 15:07.
 */
@Component
public class ZhongMengParamAdapter extends BasicParamAdapter<ZhongMengReq, ZhongMengRes> {
    public ZhongMengParamAdapter(){mappingResult = ZhongMengMacroTypeEnum.mappingResult();}
    
    @Override
    public ZhongMengReq getRequest(BidRequest bidRequest, Slot slot) {
        ZhongMengReq zhongMengReq = ZhongMengReq.builder()
                .reqInfo(setReqInfoReq(slot))
                .mobileInfo(setMobileInfo(bidRequest.getDevice(), bidRequest.getApp()))
                .networkInfo(setNetWorkInfo(bidRequest.getDevice()))
                .build();

        for (Imp imp : bidRequest.getImp()){
            zhongMengReq.setAdSlotInfo(setAdSlotInfoReq(imp, slot));

            zhongMengReq.setBidfloor(imp.getBidfloor());
            zhongMengReq.setRofit(imp.getRofit());
            zhongMengReq.setImpid(imp.getId());
            zhongMengReq.setTagid(imp.getTagid());

            return zhongMengReq;
        }
        return null;
    }

    /**
     * 手动设置  ZhongMengNetWorkInfoReq 实体
     * @param device Device
     * @return ZhongMengNetWorkInfoReq
     */
    private ZhongMengNetWorkInfoReq setNetWorkInfo(Device device){
        if (ObjectUtil.isNotEmpty(device)){
            return ZhongMengNetWorkInfoReq.builder()
                    .ua(device.getUa())
                    .ip(device.getIp())
                    .ipType(0)
                    .build();
        }
        return null;
    }

    /**
     * 手动设置  ZhongMengMobileInfoReq 实体
     * @param device Device
     * @param app App
     * @return ZhongMengMobileInfoReq
     */
    private ZhongMengMobileInfoReq setMobileInfo(Device device, App app){
        if (ObjectUtil.isNotEmpty(device)){
            return ZhongMengMobileInfoReq.builder()
                    .osVersion(device.getOsv())
                    .appVersion(app.getVer())
                    .mobileModel(device.getModel())
                    .vendor(device.getMake())
                    .appStoreVersion(device.getAppstore_ver())
                    .sysVersion(device.getSyst())
                    .connectionType(ZhongMengConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .operatorType(ZhongMengCarrierTypeReqEnum.match(device.getCarrier()))
                    .imsi(device.getImsi())
                    .imei(device.getDid())
                    .imei_md5(device.getDidmd5())
                    .oaid(device.getOaid())
                    .androidId(device.getDpid())
                    .androidId_md5(device.getDpidmd5())
                    .oaid(device.getOaid())
                    .idfa(device.getIdfa())
                    .idfa_md5(device.getIdfamd5())
                    .idfv(device.getIdfv())
                    .openUdid(device.getOpenudid())
                    .mac(device.getMac())
                    .deviceType(ZhongMengDeviceTypeEnum.match(device.getDevicetype()))
                    .osType(ZhongMengOsTypeEnum.match(device.getOs()))
                    .verCodeOfHms(device.getHmscore())
                    .screenHeight(device.getH())
                    .screenWidth(device.getW())
                    .deny(ObjectUtil.isNotEmpty(device.getPpi()) ? device.getPpi().floatValue() : 0.0F)
                    .bookMark(device.getBootmark())
                    .updateMark(device.getUpdatemark())
                    .supportHttps(true)
                    .birthTime(device.getSystem_init_time())
                    .updateTime(device.getSystem_update_sec())
                    .bootTime(device.getDevice_start_sec())
                    .memtotal(device.getMem_total())
                    .disktotal(device.getDisk_total())
                    .timeZone(device.getTime_zone())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 ZhongMengAdSlotInfoReq 实体
     * @param imp Imp
     * @param slot Slot
     * @return ZhongMengAdSlotInfoReq
     */
    private ZhongMengAdSlotInfoReq setAdSlotInfoReq(Imp imp, Slot slot){
        if (ObjectUtil.isNotEmpty(imp) && ObjectUtil.isNotEmpty(slot)){
            String mimes = "jpg,gif,png,webp";
            if (slot.getSlotTypeId().equals(5)){
                mimes = "mp4";
            }
            return ZhongMengAdSlotInfoReq.builder()
                    .mimes(mimes)
                    .slotWidth(imp.getW())
                    .slotHeight(imp.getH())
                    .minDuration(slot.getSlotTypeId().equals(5) ? 5 : null)
                    .maxDuration(slot.getSlotTypeId().equals(5) ? 100 : null)
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 setReqInfoReq 实体
     * @param slot  Slot
     * @return ZhongMengReqInfoReq
     */
    private ZhongMengReqInfoReq setReqInfoReq(Slot slot){
        return ZhongMengReqInfoReq.builder()
                .accessToken(slot.getDspSlotExt())
                .adSlotId(slot.getDspSlotCode())
                .build();
    }

    @Override
    public BidResponse getResponse(ZhongMengReq req, ZhongMengRes res, BidRequest bidRequest, Slot slot) {
        ZhongMengMultiAdItemRes multiAdItemRes = res.getAds().get(0);
        ZhongMengAdMaterialMetaRes ad = multiAdItemRes.getMaterialMetas().get(0);
        List<ZhongMengAdTrackingRes> adTracking = multiAdItemRes.getAdTracking();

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
                .title(ad.getTitle())
                .textDesc(ad.getDesc())
                .deeplink(ad.getDpUrl())
                .clickUrl(ad.getLandingUrl())
                .appPkg(ad.getPackageName())
                .appName(ad.getAppName())
                .build();

        Map<Integer, List<String>> mapTracking = new HashMap<>();
        if (ObjectUtil.isNotEmpty(adTracking)){
            adTracking.forEach(traInfo -> {
                mapTracking.put(traInfo.getTrackingEventType(), traInfo.getTrackingUrls());
            });
        }


        if (CollectionUtil.isNotEmpty(ad.getImageSrcs())){
            imgs.addAll(ad.getImageSrcs());
            creative.setWidth(ad.getMaterialWidth());
            creative.setHeight(ad.getMaterialHeight());
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP, mapTracking.get(1), ZhongMengMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, mapTracking.get(0), ZhongMengMacroTypeEnum.mappingResult()));

        if (StringUtils.hasText(ad.getVideoUrl())){
            creative.setVideoUrl(ad.getVideoUrl());
            creative.setVideoWidth(ad.getMaterialWidth());
            creative.setVideoHeight(ad.getMaterialHeight());
            creative.setDuration(ad.getVideoDuration());
            creative.setVideoSize(ObjectUtil.isNotEmpty(ad.getMaterialSize()) ? Long.valueOf(ad.getMaterialSize()) : null);

            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, mapTracking.get(100), ZhongMengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, mapTracking.get(101), ZhongMengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, mapTracking.get(102), ZhongMengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, mapTracking.get(104), ZhongMengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, mapTracking.get(105), ZhongMengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, mapTracking.get(106), ZhongMengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, mapTracking.get(107), ZhongMengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, mapTracking.get(111), ZhongMengMacroTypeEnum.mappingResult()));
        }


        if (StringUtils.hasText(creative.getAppPkg())){
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, mapTracking.get(1000), ZhongMengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, mapTracking.get(1001), ZhongMengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, mapTracking.get(1002), ZhongMengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, mapTracking.get(1003), ZhongMengMacroTypeEnum.mappingResult()));
        }

        if (StringUtils.hasText(creative.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, mapTracking.get(10000), ZhongMengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, mapTracking.get(10001), ZhongMengMacroTypeEnum.mappingResult()));
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
