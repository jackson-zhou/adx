package com.dezhong.adx.rtb.manager.puxing;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.puxing.enums.*;
import com.dezhong.adx.rtb.manager.puxing.req.PuXingReq;
import com.dezhong.adx.rtb.manager.puxing.req.bean.PuXingAppReq;
import com.dezhong.adx.rtb.manager.puxing.req.bean.PuXingDeviceReq;
import com.dezhong.adx.rtb.manager.puxing.req.bean.PuXingNetworkReq;
import com.dezhong.adx.rtb.manager.puxing.req.bean.PuXingSlotReq;
import com.dezhong.adx.rtb.manager.puxing.res.PuXingRes;
import com.dezhong.adx.rtb.manager.puxing.res.bean.PuXingAdInfosRes;
import com.dezhong.adx.rtb.manager.puxing.res.bean.PuXingEventTracksRes;
import com.dezhong.adx.rtb.manager.puxing.res.bean.PuXingMaterialRes;
import com.dezhong.adx.rtb.manager.puxing.res.bean.PuXingVideoRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author by szl on 2023/3/27 11:54.
 */
@Component
public class PuXingPatamAdapter extends BasicParamAdapter<PuXingReq, PuXingRes> {
    public PuXingPatamAdapter(){mappingResult = PuXingMacroTypeEnum.mappingResult();}

    @Override
    public PuXingReq getRequest(BidRequest bidRequest, Slot slot) {
        PuXingConfig puXingConfig = JSON.parseObject(slot.getDspSlotExt(), PuXingConfig.class);
        PuXingReq puXingReq = PuXingReq.builder()
                .reqId(getBidId())
                .posId(slot.getDspSlotCode())
                .mediaId(puXingConfig.getAppid())
                .app(setApp(bidRequest.getApp(), slot))
                .device(setDevice(bidRequest.getDevice()))
                .network(setNetwork(bidRequest.getDevice()))
                .build();
        for (Imp imp : bidRequest.getImp()){
            puXingReq.setSlot(setSlot(slot, puXingConfig, imp));

            puXingReq.setBidfloor(imp.getBidfloor());
            puXingReq.setRofit(imp.getRofit());
            puXingReq.setImpid(imp.getId());
            puXingReq.setTagid(imp.getTagid());
            return puXingReq;
        }
        return null;
    }

    /**
     * 手动设置 slot 实体
     * @param slot Slot
     * @param puXingConfig PuXingConfig
     * @param imp Imp
     * @return PuXingSlotReq
     */
    private PuXingSlotReq setSlot(Slot slot, PuXingConfig puXingConfig, Imp imp) {
        if (ObjectUtil.isNotEmpty(slot)) {
            PuXingSlotReq slotReq = PuXingSlotReq.builder()
                    .height(puXingConfig.getHeight())
                    .width(puXingConfig.getWidth())
                    .build();
            if (puXingConfig.getPass() == 1){
                slotReq.setPrice(imp.getBidfloor() + imp.getRofit());
            }
            return slotReq;
        }
        return null;
    }

    /**
     * 手动设置 Device 请求
     *
     * @param device Device
     * @return PuXingNetworkReq
     */
    private PuXingNetworkReq setNetwork(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return PuXingNetworkReq.builder()
                    .bssid(StringUtils.hasText(device.getBssid()) ? device.getBssid() : "")
                    .clientIp(device.getIp())
                    .connectionType(PuXingConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .lat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().intValue() : 0 : 0)
                    .lon(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().intValue() : 0 : 0)
                    .operatorType(PuXingCarrierTypeReqEnum.match(device.getCarrier()))
                    .timestamp(System.currentTimeMillis())
                    .type(1)
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 Device实体
     *
     * @param device Device
     * @return PuXingDeviceReq
     */
    private PuXingDeviceReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return PuXingDeviceReq.builder()
                    .aaid(device.getDpid())
                    .androidId(device.getDpid())
//                    .apiLevel(device.getOsv())
//                    .app_store_version(device.getAppstore_ver())
                    .app_store_version_code(device.getAppstore_ver())
                    .bootMark(device.getBootmark())
                    .brand(device.getMake())
                    .caid(device.getCaid())
                    .cpu_num(device.getCpu_num())
                    .dType(PuXingDeviceTypeEnum.match(device.getDevicetype()))
                    .density(ObjectUtil.isNotEmpty(device.getDip()) ? device.getDip().intValue() : 0)
                    .dpi(device.getPpi())
                    .hag(device.getHmscore())
                    .hard_disk(ObjectUtil.isNotEmpty(device.getDisk_total()) ? device.getDisk_total().intValue() : null)
                    .hms(device.getHmscore())
                    .hwv(device.getModel())
                    .idfa(device.getIdfa())
                    .imei(device.getDid())
                    .imsi(device.getImsi())
                    .mac(device.getMac())
                    .mccmnc(PuXingCarrierTypeSReqEnum.match(device.getCarrier()))
                    .md5AndroidId(device.getDpidmd5())
                    .md5Idfa(device.getIdfamd5())
                    .md5Imei(device.getDidmd5())
                    .md5Mac(device.getMacmd5())
                    .md5Oaid(device.getOaidmd5())
                    .memory(ObjectUtil.isNotEmpty(device.getMem_total()) ? device.getMem_total().intValue() : 0)
                    .model(device.getModel())
                    .oaid(device.getOaid())
                    .openudid(device.getOpenudid())
                    .os(PuXingOsTypeEnum.match(device.getOs()))
                    .ov(device.getOsv())
                    .ppi(device.getPpi())
                    .resolution(ObjectUtil.isNotEmpty(device.getW()) && ObjectUtil.isNotEmpty(device.getH()) ? device.getW() + "*" + device.getH() : "0*0")
                    .rom_version(device.getRomv())
                    .screenHeight(device.getH())
                    .screenWidth(device.getW())
                    .ua(device.getUa())
                    .updateMark(device.getUpdatemark())
                    .vendor(device.getMake())
                    .screenOrientation(PuXingOrientationEnum.match(device.getOrientation()))
                    .apiLevel(0)
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 app实体
     *
     * @param app  App
     * @param slot Slot
     * @return PuXingAppReq
     */
    private PuXingAppReq setApp(App app, Slot slot) {
        if (ObjectUtil.isNotEmpty(app) && ObjectUtil.isNotEmpty(slot)) {
            return PuXingAppReq.builder()
                    .appName(app.getName())
                    .appVersion(app.getVer())
                    .packageName(app.getBundle())
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(PuXingReq req, PuXingRes res, BidRequest bidRequest, Slot slot) {
        PuXingAdInfosRes ad = res.getAdInfos().get(0);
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
                .basePrice(ObjectUtil.isNotEmpty(ad.getPrice()) ? ad.getPrice() : 0)
                .build();

        Creative creative = Creative.builder()
                .clickUrl(StringUtils.hasText(ad.getClickUrl()) ? ad.getClickUrl() : ad.getLandingUrl())
                .deeplink(ad.getDeeplink())
                .build();
        if (StringUtils.hasText(ad.getAppName()) || StringUtils.hasText(ad.getPackageName())){
            creative.setAppName(ad.getAppName());
            creative.setAppPkg(ad.getPackageName());
        }

        if (ObjectUtil.isNotEmpty(ad.getMaterial())){
            PuXingMaterialRes adInfo = ad.getMaterial();
            creative.setTitle(adInfo.getTitle());
            creative.setTextDesc(adInfo.getDesc());
            creative.setWidth(adInfo.getMaterialWidth());
            creative.setHeight(adInfo.getMaterialHeight());
            imgs.addAll(adInfo.getImgList());
        }else if (ObjectUtil.isNotEmpty(ad.getVideo())){
            PuXingVideoRes adVideo = ad.getVideo();
            creative.setVideoUrl(adVideo.getUrl());
            creative.setVideoSize(adVideo.getSize().longValue());
        }
        if (ObjectUtil.isNotEmpty(ad.getEventTracks())){
            PuXingEventTracksRes eT = ad.getEventTracks();
            tracking.add(macroSubstitution(EventTypeEnum.IMP, eT.getImp(), PuXingMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.CLICK, eT.getClk(), PuXingMacroTypeEnum.mappingResult()));

            if (StringUtils.hasText(creative.getAppPkg())){
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, eT.getDs(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, eT.getDc(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, eT.getIS(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, eT.getIc(), PuXingMacroTypeEnum.mappingResult()));
            }

            if (StringUtils.hasText(creative.getDeeplink())){
                tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, eT.getDp(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, eT.getDpFail(), PuXingMacroTypeEnum.mappingResult()));
            }

            if (StringUtils.hasText(creative.getVideoUrl())){
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_SUCCESS, eT.getLoadPlay(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_FAIL, eT.getLoadFailPlay(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, eT.getStartPlay(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, eT.getClosePlay(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, eT.getFullScreenPlay(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNFULL, eT.getExitFullScreenPlay(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, eT.getStopPlay(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, eT.getResumePlay(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, eT.getUnMutePlay(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, eT.getCompletePlay(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, eT.getSkip(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, eT.getFirstQuartilePlay(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, eT.getMidpointPlay(), PuXingMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, eT.getThirdQuartilePlay(), PuXingMacroTypeEnum.mappingResult()));
            }
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
