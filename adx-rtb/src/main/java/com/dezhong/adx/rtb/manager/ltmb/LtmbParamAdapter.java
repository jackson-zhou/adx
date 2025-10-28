package com.dezhong.adx.rtb.manager.ltmb;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.ltmb.enums.*;
import com.dezhong.adx.rtb.manager.ltmb.req.LtmbReq;
import com.dezhong.adx.rtb.manager.ltmb.req.bean.*;
import com.dezhong.adx.rtb.manager.ltmb.res.LtmbRes;
import com.dezhong.adx.rtb.manager.ltmb.res.bean.LtmbAppRes;
import com.dezhong.adx.rtb.manager.ltmb.res.bean.LtmbBidRes;
import com.dezhong.adx.rtb.manager.ltmb.res.bean.LtmbVideoRes;
import com.dezhong.adx.rtb.util.AesUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.*;

/**
 * @author by szl on 2024/4/2 10:39.
 */
@Component
public class LtmbParamAdapter extends BasicParamAdapter<LtmbReq, LtmbRes> {
    public LtmbParamAdapter() {
        mappingResult = LtmbMacroTypeEnum.mappingResult();
    }

    @Override
    public LtmbReq getRequest(BidRequest bidRequest, Slot slot) {
        LtmbConfig config = JSON.parseObject(slot.getDspSlotExt(), LtmbConfig.class);

        LtmbReq ltmbReq = LtmbReq.builder()
                .device(setDevice(bidRequest.getDevice()))
                .network(setNetwork(bidRequest.getDevice()))
                .geo(setGeo(bidRequest.getDevice()))
                .app(setApp(bidRequest.getApp(), config))
                .build();

        for (Imp imp : bidRequest.getImp()) {
            ltmbReq.setImp(setImp(imp, slot, config));
            ltmbReq.setBidfloorx(ObjectUtil.isNotEmpty(imp.getBidfloor()) ? String.valueOf(imp.getBidfloor() + imp.getRofit()) : null);

            ltmbReq.setBidfloor(imp.getBidfloor());
            ltmbReq.setRofit(imp.getRofit());
            ltmbReq.setImpid(imp.getId());
            ltmbReq.setTagid(imp.getTagid());
            return ltmbReq;
        }
        return null;
    }

    /**
     * 手动设置 App 实体
     *
     * @param app  App
     * @param slot Slot
     * @return LtmbAppReq
     */
    private LtmbAppReq setApp(App app, LtmbConfig config) {
        if (ObjectUtil.isNotEmpty(app)) {
            return LtmbAppReq.builder()
                    .id(config.getAppId())
                    .name(app.getName())
                    .bundle(app.getBundle())
                    .ver(app.getVer())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 geo 实体
     *
     * @param device Device
     * @return LtmbGeoReq
     */
    private LtmbGeoReq setGeo(Device device) {
        if (ObjectUtil.isNotEmpty(device) && ObjectUtil.isNotEmpty(device.getGeo())) {
            return LtmbGeoReq.builder()
                    .lat(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                    .lon(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 network 实体
     *
     * @param device Device
     * @return LtmbNetworkReq
     */
    private LtmbNetworkReq setNetwork(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return LtmbNetworkReq.builder()
                    .ip(device.getIp())
                    .connection_type(LtmbConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .ip(device.getIp())
                    .carrier(LtmbCarrierTypeReqEnum.match(device.getCarrier()))
                    .build();
        }
        return null;
    }

    /**
     * 手动设置  LtmbImpReq 实体
     *
     * @param imp  Imp
     * @param slot Slot
     * @return LtmbImpReq
     */
    private LtmbImpReq setImp(Imp imp, Slot slot, LtmbConfig config) {
        if (ObjectUtil.isNotEmpty(imp) && ObjectUtil.isNotEmpty(slot)) {
            return LtmbImpReq.builder()
                    .id(imp.getId())
                    .tagid(slot.getDspSlotCode())
                    .video(slot.getDspSlotTypeId().equals(5) ? LtmbVideoReq.builder().w(config.getWidth()).h(config.getHeight()).build() : null)
                    .natives(slot.getDspSlotTypeId().equals(4) ? LtmbNativesReq.builder().w(config.getWidth()).h(config.getHeight()).build() : null)
                    .dplink(1)
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 device 实体
     *
     * @param device Device
     * @return LtmbDeviceReq
     */
    private LtmbDeviceReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return LtmbDeviceReq.builder()
                    .mac(device.getMac())
                    .mac_md5(device.getMacmd5())
                    .android_id(device.getDpid())
                    .androidId_md5(device.getDpidmd5())
                    .oaid(device.getOaid())
                    .oaid_md5(device.getOaidmd5())
                    .imsi(device.getImsi())
                    .idfa(device.getIdfa())
                    .idfa_md5(device.getIdfamd5())
                    .openudid(device.getOpenudid())
                    .idfv(device.getIdfv())
                    .imei(device.getDid())
                    .imei_md5(device.getDidmd5())
                    .caid(device.getCaid())
                    .screen_orientation(LtmbOrientationEnum.match(device.getOrientation()))
                    .screen_density(device.getDip())
                    .screenHeight(device.getH())
                    .screenWidth(device.getW())
                    .appstoreVersion(device.getAppstore_ver())
                    .ost(LtmbOsTypeEnum.match(device.getOs()))
                    .osv(device.getOsv())
                    .device_type(LtmbDeviceTypeEnum.match(device.getDevicetype()))
                    .user_agent(device.getUa())
                    .ppi(device.getPpi())
                    .make(device.getMake())
                    .model(device.getModel())
                    .brand(device.getMake())
                    .hwverCodeOfHms(device.getHmscore())
                    .romversion(device.getRomv())
                    .elapsetime(device.getDevice_start_sec())
                    .syscompilingtime(device.getSyst())
                    .boot_mark(device.getBootmark())
                    .update_mark(device.getUpdatemark())
                    .mb_time(device.getSystem_update_sec())
                    .mem_total(ObjectUtil.isNotEmpty(device.getMem_total()) ? device.getMem_total().intValue() : null)
                    .disk_total(ObjectUtil.isNotEmpty(device.getDisk_total()) ? device.getDisk_total().intValue() : null)
                    .country_code(device.getCountry())
                    .local_tz_name(device.getTime_zone())
                    .language(device.getLanguage())
                    .cpu_num(ObjectUtil.isNotEmpty(device.getCpu_num()) ? device.getCpu_num().toString() : null)
                    .osl(device.getOsl())
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(LtmbReq req, LtmbRes res, BidRequest bidRequest, Slot slot) {
        LtmbBidRes ad = res.getSeatbid().get(0).getBid().get(0);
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
                .nurl(ad.getNurl())
                .build();

        Creative creative = Creative.builder()
                .title(ad.getTitle())
                .textDesc(ad.getDesc())
                .clickUrl(ad.getClickurl())
                .deeplink(ad.getDeeplink())

                .build();

        if (CollectionUtil.isNotEmpty(ad.getImages())) {
            imgs.addAll(ad.getImages());
        }
        if (ObjectUtil.isNotEmpty(ad.getVideo())) {
            LtmbVideoRes videoRes = ad.getVideo();
            creative.setVideoUrl(videoRes.getUrl());
            creative.setVideoWidth(videoRes.getW());
            creative.setVideoHeight(videoRes.getH());
            creative.setDuration(videoRes.getDuration());

            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, ad.getVideoCloseMurls(), LtmbMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, ad.getVideoStartMurls(), LtmbMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, ad.getVideoEndMurls(), LtmbMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, ad.getVideoSkipMurls(), LtmbMacroTypeEnum.mappingResult()));

            if (CollectionUtil.isNotEmpty(ad.getTracking())) {
                Map<String, List<String>> trMap = new HashMap<>();
                ad.getTracking().forEach(info -> trMap.put(info.getEvent(), info.getUrls()));

                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, trMap.get("VIDEO_SKIP"), LtmbMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, trMap.get("VIDEO_MUTE"), LtmbMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, trMap.get("VIDEO_UNMUTE"), LtmbMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, trMap.get("VIDEO_PAUSE"), LtmbMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, trMap.get("VIDEO_REPLAY"), LtmbMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, trMap.get("VIDEO_FULL"), LtmbMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNFULL, trMap.get("VIDEO_UNFULL"), LtmbMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_SUCCESS, trMap.get("VIDEO_LOAD_SUCCESS"), LtmbMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_FAIL, trMap.get("VIDEO_LOAD_ FAIL"), LtmbMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, trMap.get("VIDEO_ONE_QUARTER"), LtmbMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, trMap.get("VIDEO_HALF"), LtmbMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, trMap.get("VIDEO_THREE_QUARTER"), LtmbMacroTypeEnum.mappingResult()));
            }
        }

        if (ObjectUtil.isNotEmpty(ad.getApp())) {
            LtmbAppRes appRes = ad.getApp();
            creative.setAppName(appRes.getName());
            creative.setAppPkg(appRes.getBundle());
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getShowMurls(), LtmbMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClickMurls(), LtmbMacroTypeEnum.mappingResult()));

        if (StringUtils.hasText(creative.getAppPkg())) {
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getDstartMurls(), LtmbMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getDendMurls(), LtmbMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getInstallMurls(), LtmbMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getInendMurls(), LtmbMacroTypeEnum.mappingResult()));
        }

        if (StringUtils.hasText(creative.getDeeplink())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDeeplinkSucc(), LtmbMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, ad.getDeeplinkFail(), LtmbMacroTypeEnum.mappingResult()));
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

    public static void main(String[] args) {
        System.out.println(AesUtil.encryptBase64Encode("1000", "18iJ12GusR2Bkw31"));
    }
}
