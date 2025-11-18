package com.dezhong.adx.rtb.manager.mitu;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.mitu.enums.*;
import com.dezhong.adx.rtb.manager.mitu.req.MiTuReq;
import com.dezhong.adx.rtb.manager.mitu.res.MiTuRes;
import com.dezhong.adx.rtb.manager.mitu.res.bean.MiTuAdRes;
import com.dezhong.adx.rtb.manager.mitu.res.bean.MiTuEventRes;
import com.dezhong.adx.rtb.manager.mitu.res.bean.MiTuVideoEventRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Component
public class MiTuParamAdapter extends BasicParamAdapter<MiTuReq, MiTuRes> {
    public MiTuParamAdapter() {
        mappingResult = MiTuMacroTypeEnum.mappingResult();
    }

    @Override
    public MiTuReq getRequest(BidRequest bidRequest, Slot slot) {
        if (ObjectUtil.isEmpty(bidRequest.getApp()) || ObjectUtil.isEmpty(bidRequest.getDevice())) {
            return null;
        }
        App app = bidRequest.getApp();
        Device device = bidRequest.getDevice();
        for (Imp imp : bidRequest.getImp()){
            MiTuReq miTuReq = MiTuReq.builder()
                    .ad_type(slot.getSlotTypeId())
                    .app_name(app.getName())
                    .app_version(app.getVer())
                    .pkg_name(app.getBundle())
                    .platform(MiTuOsTypeCodeEnum.match(device.getOs()))
                    .make(device.getMake())
                    .model(device.getModel())
                    .brand(device.getMake())
                    .hwv(device.getModel())
                    .os(MiTuOsTypeEnum.match(device.getOs()))
                    .os_version(device.getOsv())
                    .android_id(device.getDpid())
                    .auidmd5(device.getDpidmd5())
                    .imei(device.getDid())
                    .imeimd5(device.getDidmd5())
                    .imsi(device.getImsi())
                    .oaid(device.getOaid())
                    .idfa(device.getIdfa())
                    .idfv(device.getIdfv())
                    .openudid(device.getOpenudid())
                    .caid(device.getCaid())
                    .ip(device.getIp())
                    .ua(device.getUa())
                    .mac(device.getMac())
                    .macmd5(device.getMacmd5())
                    .density(ObjectUtil.isNotEmpty(device.getPpi()) ? device.getPpi().toString() : "0")
                    .ppi(device.getPpi())
                    .dpi(ObjectUtil.isNotEmpty(device.getDip()) ? device.getDip().intValue() : 0)
                    .screen_height(device.getH())
                    .screen_width(device.getW())
                    .screen_orient(MiTuOrientationEnum.match(device.getOrientation()))
                    .app_store_version(device.getAppstore_ver())
                    .rom_version(device.getRomv())
                    .net_type(MiTuConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .carrier(MiTuCarrierTypeReqEnum.match(device.getCarrier()))
                    .bssid(device.getBssid())
                    .wifi_mac(device.getBssid())
                    .serialno(device.getSerialno())
                    .boot_mark(device.getBootmark())
                    .update_mark(device.getUpdatemark())
                    .os_compiling_time(device.getSyst()).sys_memory(ObjectUtil.isNotEmpty(device.getMem_total()) ? device.getMem_total().toString() : "0")
                    .sys_disksize(ObjectUtil.isNotEmpty(device.getDisk_total()) ? device.getDisk_total().toString() : "0")
                    .cpu_num(device.getCpu_num())
                    .hms_ver(device.getHmscore())
                    .gps_type(1)
                    .latitude(ObjectUtil.isNotEmpty(device.getGeo()) ? ObjectUtil.isNotEmpty(device.getGeo().getLat()) ? device.getGeo().getLat() : 0 : 0)
                    .longitude(ObjectUtil.isNotEmpty(device.getGeo()) ? ObjectUtil.isNotEmpty(device.getGeo().getLon()) ? device.getGeo().getLon() : 0 : 0)
                    .support_deeplink(1)
                    .support_universal(1)
                    .build();

            miTuReq.setBidfloor(imp.getBidfloor());
            miTuReq.setRofit(imp.getRofit());
            miTuReq.setImpid(imp.getId());
            miTuReq.setTagid(imp.getTagid());
            return miTuReq;
        }
        return null;
    }

    @Override
    public BidResponse getResponse(MiTuReq req, MiTuRes res, BidRequest bidRequest, Slot slot) {
        MiTuAdRes ad = res.getData();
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
                .width(ad.getAd_width())
                .height(ad.getAd_height())
                .deeplink(ad.getDeeplink())
                .clickUrl(ad.getClk())
                .build();

        if (ObjectUtil.isNotEmpty(ad.getAppinfo())) {
            creative.setAppName(ad.getAppinfo().getApp_name());
            creative.setAppPkg(ad.getAppinfo().getPackage_name());
        }

        if (ObjectUtil.isNotEmpty(ad.getVideo())) {
            creative.setVideoUrl(ad.getVideo().getUrl());
            imgs.add(ad.getVideo().getCover());
            creative.setVideoHeight(ad.getVideo().getHeight());
            creative.setVideoWidth(ad.getVideo().getWidth());
            creative.setDuration(ad.getVideo().getDuration().intValue());
            if (ObjectUtil.isNotEmpty(ad.getVideo_event())) {
                MiTuVideoEventRes videoEventRes = ad.getVideo_event();
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, replaceTheMacro(videoEventRes.getStart_tracks(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLICK, replaceTheMacro(videoEventRes.getClick_tracks(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, replaceTheMacro(videoEventRes.getComplete_tracks(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, replaceTheMacro(videoEventRes.getSkip_tracks(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, replaceTheMacro(videoEventRes.getStop_tracks(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, replaceTheMacro(videoEventRes.getUnstop_tracks(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, replaceTheMacro(videoEventRes.getMute_tracks(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, replaceTheMacro(videoEventRes.getUnmute_tracks(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, replaceTheMacro(videoEventRes.getPlay_first_quartile_tracks(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, replaceTheMacro(videoEventRes.getPlay_midpoint_tracks(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, replaceTheMacro(videoEventRes.getPlay_third_quartile_tracks(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, replaceTheMacro(videoEventRes.getClose_tracks(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
            }
        } else if (CollectionUtil.isNotEmpty(ad.getImgs())) {
            imgs.addAll(ad.getImgs());
        }

        MiTuEventRes eventRes = ad.getEvent();

        tracking.add(macroSubstitution(EventTypeEnum.IMP, replaceTheMacro(eventRes.getShow(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, replaceTheMacro(eventRes.getClick(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));

        //判断是否下载类
        if (CollectionUtil.isNotEmpty(eventRes.getStart_down())) {
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, replaceTheMacro(eventRes.getShow(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, replaceTheMacro(eventRes.getDown_done(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, replaceTheMacro(eventRes.getStart_install(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, replaceTheMacro(eventRes.getInstall_done(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
        }

        if (StringUtils.hasText(creative.getDeeplink())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, replaceTheMacro(eventRes.getOpen_app_success(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, replaceTheMacro(eventRes.getOpen_app_false(), req.getIp(), req.getUa()), MiTuMacroTypeEnum.mappingResult()));
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

    private List<String> replaceTheMacro(List<String> urls, String ip, String ua) {
        List<String> replaceUrls = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(urls)){
            urls.forEach(url -> {
                replaceUrls.add(url.replace("__CLICKAREA__", "1").replace("__IP__", ip).replace("__UA__", ua));
            });
        }
        return replaceUrls;
    }
}
