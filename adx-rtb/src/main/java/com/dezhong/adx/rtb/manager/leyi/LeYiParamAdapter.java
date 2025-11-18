package com.dezhong.adx.rtb.manager.leyi;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.App;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Creative;
import com.dezhong.adx.rtb.bean.bid.Device;
import com.dezhong.adx.rtb.bean.bid.Imp;
import com.dezhong.adx.rtb.bean.bid.Track;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.leyi.enums.LeYiMacroTypeEnum;
import com.dezhong.adx.rtb.manager.leyi.enums.LeYiMatchObject;
import com.dezhong.adx.rtb.manager.leyi.req.LeYiReq;
import com.dezhong.adx.rtb.manager.leyi.req.bean.LeYiAppReq;
import com.dezhong.adx.rtb.manager.leyi.req.bean.LeYiDeviceReq;
import com.dezhong.adx.rtb.manager.leyi.req.bean.LeYiExtReq;
import com.dezhong.adx.rtb.manager.leyi.req.bean.LeYiImpReq;
import com.dezhong.adx.rtb.manager.leyi.res.LeYiRes;
import com.dezhong.adx.rtb.manager.leyi.res.bean.LeYiBidRes;
import com.dezhong.adx.rtb.manager.leyi.res.bean.LeYiImageRes;
import com.dezhong.adx.rtb.manager.leyi.res.bean.LeYiVideoRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 *
 * @version v.1.0.0
 * @author: szl
 * @date: 2023/02/13 10:30
 */
@Slf4j
@Component
public class LeYiParamAdapter extends BasicParamAdapter<LeYiReq, LeYiRes> {
    public LeYiParamAdapter(){mappingResult = LeYiMacroTypeEnum.mappingResult();}

    @Override
    public LeYiReq getRequest(BidRequest bidRequest, Slot slot) {
        LeYiConfig leYiConfig = JSON.parseObject(slot.getDspSlotExt(), LeYiConfig.class);
        LeYiReq leYiReq = LeYiReq.builder()
                .id(getBidId())
                .channel_id(leYiConfig.getChannelId())
                .app_id(leYiConfig.getReqAppId())
                .app(setApp(bidRequest.getApp(), leYiConfig.getAppToId()))
                .device(setDevice(bidRequest.getDevice()))
                .ext(setExt(bidRequest.getDevice()))
                .tmax(350)
                .build();
        for (Imp imp : bidRequest.getImp()){
            leYiReq.setImp(Collections.singletonList(setImp(imp, slot)));

            leYiReq.setBidfloor(imp.getBidfloor());
            leYiReq.setRofit(imp.getRofit());
            leYiReq.setImpid(imp.getId());
            leYiReq.setTagid(imp.getTagid());
            return leYiReq;
        }
        return null;
    }

    /**
     * 手动设置 ext 实体
     * @param device Device
     * @return LeYiExtReq
     */
    private LeYiExtReq setExt(Device device){
        if (ObjectUtil.isNotEmpty(device)){
            return LeYiExtReq.builder()
                    .device_start_sec(device.getDevice_start_sec())
                    .country(device.getCountry())
                    .language(device.getLanguage())
                    .device_name_md5(device.getDevice_name_md5())
                    .physical_memory_byte(ObjectUtil.isNotEmpty(device.getMem_total()) ? device.getMem_total().toString() : null)
                    .harddisk_size_byte(ObjectUtil.isNotEmpty(device.getDisk_total()) ? device.getDisk_total().toString() : null)
                    .system_update_sec(device.getSystem_update_sec())
                    .time_zone(device.getTime_zone())
                    .hms_version(device.getHmscore())
                    .compiling_time(device.getSyst())
                    .rom_version(device.getRomv())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 Device 实体
     * @param device Device
     * @return LeYiDeviceReq
     */
    private LeYiDeviceReq setDevice(Device device){
        if (ObjectUtil.isNotEmpty(device)){
            return LeYiDeviceReq.builder()
                    .ua(device.getUa())
                    .ip(device.getIp())
                    .oaid(device.getOaid())
                    .did(device.getDid())
                    .dpid(device.getDpid())
                    .mac(device.getMac())
                    .idfa(device.getIdfa())
                    .carrier(LeYiMatchObject.matchCarrierType(device.getCarrier()))
                    .make(device.getMake())
                    .model(device.getModel())
                    .os(LeYiMatchObject.matchOsType(device.getOs()))
                    .osv(StringUtils.hasText(device.getUa()) && !device.getOs().equals(OsTypeEnum.IOS) ? device.getUa().split("Android ")[1].split(";")[0] : "")
                    .w(device.getW())
                    .h(device.getH())
                    .connection_type(LeYiMatchObject.matchConnectionType(device.getConnectiontype()))
                    .device_type(LeYiMatchObject.matchDeviceType(device.getDevicetype()))
                    .lat(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                    .lon(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                    .ppi(device.getPpi())
                    .boot_mark(device.getBootmark())
                    .update_mark(device.getUpdatemark())
                    .store_ver(device.getAppstore_ver())
                    .caid(device.getCaid())
                    .openudid(device.getOpenudid())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 app实体
     * @param app  App
     * @param appId String
     * @return LeYiAppReq
     */
    private LeYiAppReq setApp(App app, String appId){
        if (ObjectUtil.isNotEmpty(app) && StringUtils.hasText(appId)){
            return LeYiAppReq.builder()
                    .id(appId)
                    .name(app.getName())
                    .ver(app.getVer())
                    .bundle(app.getBundle())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 imp实体
     * @param imp Imp
     * @param slot Slot
     * @return LeYiImpReq
     */
    private LeYiImpReq setImp(Imp imp, Slot slot){
        if (ObjectUtil.isNotEmpty(imp) && ObjectUtil.isNotEmpty(slot)){
            return LeYiImpReq.builder()
                    .id(imp.getId())
                    .slot_id(slot.getDspSlotCode())
                    .slot_type(LeYiMatchObject.matchSloType(slot.getSlotTypeId()))
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(LeYiReq req, LeYiRes res, BidRequest bidRequest, Slot slot) {
        LeYiBidRes ad = res.getSeatbid().get(0).getBid().get(0);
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
        if (slot.getDspSettlementType().equals(0)){
            bidResponse.setBasePrice(slot.getDspBidFloor());
        }
        Creative creative = Creative.builder()
                .appName(ad.getAppname())
                .appPkg(ad.getBundle())
                .title(ad.getTitle())
                .textDesc(ad.getDes())
                .clickUrl(StringUtils.hasText(ad.getFile_url()) ? ad.getFile_url() :
                        StringUtils.hasText(ad.getLanding_url()) ? ad.getLanding_url() : null)
                .deeplink(ad.getDeeplink())
                .build();

        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImp_tracks(), LeYiMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClick_tracks(), LeYiMacroTypeEnum.mappingResult()));

        //判断是否下载类
        if (StringUtils.hasText(ad.getFile_url())){
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getDown_start_tracks(), LeYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getDown_complete_tracks(), LeYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getInstall_start_tracks(), LeYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getInstall_complete_tracks(), LeYiMacroTypeEnum.mappingResult()));
        }

        if (StringUtils.hasText(creative.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDp_tracks(), LeYiMacroTypeEnum.mappingResult()));
        }

        if (ObjectUtil.isNotEmpty(ad.getImage()) && StringUtils.hasText(ad.getImage().getUrl())){
            LeYiImageRes image = ad.getImage();
            imgs.add(image.getUrl());
            creative.setHeight(image.getH());
            creative.setWidth(image.getW());
        }else if (CollectionUtil.isNotEmpty(ad.getImages()) && ObjectUtil.isNotEmpty(ad.getImages().get(0)) && StringUtils.hasText(ad.getImages().get(0).getUrl())){
            ad.getImages().forEach(img -> {
                imgs.add(img.getUrl());
                creative.setWidth(img.getW());
                creative.setHeight(img.getH());
            });
        }else if (ObjectUtil.isNotEmpty(ad.getVideo())){
            LeYiVideoRes video = ad.getVideo();
            creative.setVideoUrl(video.getUrl());
            creative.setDuration(video.getDuration());
            creative.setVideoHeight(video.getH());
            creative.setVideoWidth(video.getW());

            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, ad.getVideo_start_tracks(), LeYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, ad.getVideo_play_first_quartile_tracks(), LeYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, ad.getVideo_play_midpoint_tracks(), LeYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, ad.getVideo_play_third_quartile_tracks(), LeYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, ad.getVideo_mute_tracks(), LeYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, ad.getVideo_unmute_tracks(), LeYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLICK, ad.getVideo_click_tracks(), LeYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, ad.getVideo_complete_tracks(), LeYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, ad.getVideo_skip_tracks(), LeYiMacroTypeEnum.mappingResult()));

        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
