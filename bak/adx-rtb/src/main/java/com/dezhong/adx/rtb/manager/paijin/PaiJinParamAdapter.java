package com.dezhong.adx.rtb.manager.paijin;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.paijin.enums.*;
import com.dezhong.adx.rtb.manager.paijin.req.PaiJinReq;
import com.dezhong.adx.rtb.manager.paijin.req.bean.PaiJinAppReq;
import com.dezhong.adx.rtb.manager.paijin.req.bean.PaiJinDeviceReq;
import com.dezhong.adx.rtb.manager.paijin.req.bean.PaiJinNetworkReq;
import com.dezhong.adx.rtb.manager.paijin.res.PaiJinRes;
import com.dezhong.adx.rtb.manager.paijin.res.bean.PaiJinAdsRes;
import com.dezhong.adx.rtb.manager.paijin.res.bean.PaiJinMetaGroupRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.*;

/**
 * @author by szl on 2023/10/13 16:29.
 */
@Component
public class PaiJinParamAdapter extends BasicParamAdapter<PaiJinReq, PaiJinRes> {
    public PaiJinParamAdapter(){mappingResult = PaiJinMacroTypeEnum.mappingResult();}

    @Override
    public PaiJinReq getRequest(BidRequest bidRequest, Slot slot) {
        PaiJinReq paiJinReq = PaiJinReq.builder()
                .requestId(getBidId())
                .channelId(slot.getDspSlotCode())
                .secure(1)
                .device(setDevice(bidRequest.getDevice()))
                .app(setApp(bidRequest.getApp()))
                .network(setNetwork(bidRequest.getDevice()))
                .build();
        for (Imp imp : bidRequest.getImp()){
            paiJinReq.setFloorPrice(imp.getBidfloor() + imp.getRofit());

            paiJinReq.setBidfloor(imp.getBidfloor());
            paiJinReq.setRofit(imp.getRofit());
            paiJinReq.setImpid(imp.getId());
            paiJinReq.setTagid(imp.getTagid());
            return paiJinReq;
        }
        return null;
    }

    /**
     * 手动设置 network 实体
     * @param device Device
     * @return PaiJinNetworkReq
     */
    private PaiJinNetworkReq setNetwork(Device device){
        if (ObjectUtil.isNotEmpty(device)){
            return PaiJinNetworkReq.builder()
                    .ip(device.getIp())
                    .connectionType(PaiJinConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .operatorType(PaiJinCarrierTypeReqEnum.match(device.getCarrier()))
                    .lat(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                    .lon(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 app 实体
     * @param app App
     * @return PaiJinAppReq
     */
    private PaiJinAppReq setApp(App app){
        if (ObjectUtil.isNotEmpty(app)){
            return PaiJinAppReq.builder()
                    .bundle(app.getBundle())
                    .appName(app.getName())
                    .version(app.getVer())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 device 实体
     * @param device Device
     * @return PaiJinDeviceReq
     */
    private PaiJinDeviceReq setDevice(Device device){
        if (ObjectUtil.isNotEmpty(device)){
            return PaiJinDeviceReq.builder()
                    .idfa(device.getIdfa())
                    .imei(device.getDid())
                    .mac(device.getMac())
                    .androidId(device.getDpid())
                    .oaid(device.getOaid())
                    .model(device.getModel())
                    .vendor(device.getMake())
                    .screenHeight(device.getH())
                    .screenWidth(device.getW())
                    .osType(PaiJinOsTypeEnum.match(device.getOs()))
                    .osVersion(device.getOsv())
                    .deviceType(PaiJinDeviceTypeEnum.match(device.getDevicetype()))
                    .ua(device.getUa())
                    .ppi(device.getPpi())
                    .screenOrientation(PaiJinOrientationEnum.match(device.getOrientation()))
                    .brand(device.getMake())
                    .imsi(device.getImsi())
                    .macMd5(device.getMacmd5())
                    .androididMd5(device.getDidmd5())
                    .idfaMd5(device.getIdfamd5())
                    .bootMark(device.getBootmark())
                    .updateMark(device.getUpdatemark())
                    .deviceStartSec(device.getDevice_name_md5())
                    .physicalMemoryByte(ObjectUtil.isNotEmpty(device.getMem_total()) ? String.valueOf(device.getMem_total()) : null)
                    .harddiskSizeByte(ObjectUtil.isNotEmpty(device.getDisk_total()) ? String.valueOf(device.getDisk_total()) : null)
                    .systemUpdateSec(device.getSystem_update_sec())
                    .country(device.getCountry())
                    .language(device.getLanguage())
                    .timeZone(device.getTime_zone())
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(PaiJinReq req, PaiJinRes res, BidRequest bidRequest, Slot slot) {
        PaiJinAdsRes ad = res.getAds().get(0);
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
                .basePrice(ad.getFloorPrice())
                .build();

        Creative creative = new Creative();
        if (CollectionUtil.isNotEmpty(ad.getMetaGroup())){
            PaiJinMetaGroupRes metaGroupRes = ad.getMetaGroup().get(0);

            creative.setWidth(metaGroupRes.getMaterialWidth());
            creative.setHeight(metaGroupRes.getMaterialHeight());
            creative.setTitle(metaGroupRes.getAdTitle());
            creative.setTextDesc(metaGroupRes.getAdMark());
            creative.setClickUrl(StringUtils.hasText(metaGroupRes.getClickUrl()) ? metaGroupRes.getClickUrl() : metaGroupRes.getDownloadLink());
            creative.setDeeplink(metaGroupRes.getDeepLink());
            creative.setAppPkg(metaGroupRes.getPackageName());
            creative.setAppName(metaGroupRes.getBrandName());

            if (CollectionUtil.isNotEmpty(metaGroupRes.getImageUrl())){
                imgs.addAll(metaGroupRes.getImageUrl());
            }
            if (StringUtils.hasText(metaGroupRes.getVideoUrl())){
                creative.setVideoUrl(metaGroupRes.getVideoUrl());
                creative.setDuration(metaGroupRes.getVideoDuration());
                creative.setVideoWidth(metaGroupRes.getVideoWidth());
                creative.setVideoHeight(metaGroupRes.getVideoHeight());

                if (CollectionUtil.isNotEmpty(ad.getTracks())){
                    Map<String, List<String>> trackMap = new HashMap<>();
                    ad.getTracks().forEach(info -> trackMap.put(info.getType(), info.getUrls()));

                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, trackMap.get("101000"), PaiJinMacroTypeEnum.mappingResult()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, trackMap.get("101001"), PaiJinMacroTypeEnum.mappingResult()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, trackMap.get("101002"), PaiJinMacroTypeEnum.mappingResult()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, trackMap.get("101005"), PaiJinMacroTypeEnum.mappingResult()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, trackMap.get("101006"), PaiJinMacroTypeEnum.mappingResult()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, trackMap.get("101012"), PaiJinMacroTypeEnum.mappingResult()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNFULL, trackMap.get("101013"), PaiJinMacroTypeEnum.mappingResult()));
                }

            }

            tracking.add(macroSubstitution(EventTypeEnum.IMP, metaGroupRes.getWinNoticeUrls(), PaiJinMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.CLICK, metaGroupRes.getWinCNoticeUrls(), PaiJinMacroTypeEnum.mappingResult()));

            if (StringUtils.hasText(creative.getAppPkg())){
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, metaGroupRes.getArrDownloadTrackUrl(), PaiJinMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, metaGroupRes.getArrDownloadedTrakUrl(), PaiJinMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, metaGroupRes.getArrIntallTrackUrl(), PaiJinMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, metaGroupRes.getArrIntalledTrackUrl(), PaiJinMacroTypeEnum.mappingResult()));
            }

            if (StringUtils.hasText(creative.getDeeplink())){
                tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, metaGroupRes.getDpSuccessTrackUrl(), PaiJinMacroTypeEnum.mappingResult()));
            }
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
