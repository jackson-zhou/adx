package com.dezhong.adx.rtb.manager.youxuan;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.youxuan.enums.*;
import com.dezhong.adx.rtb.manager.youxuan.req.YouXuanReq;
import com.dezhong.adx.rtb.manager.youxuan.req.bean.*;
import com.dezhong.adx.rtb.manager.youxuan.res.YouXuanRes;
import com.dezhong.adx.rtb.manager.youxuan.res.bean.*;
import com.dezhong.adx.rtb.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @author Szl Create on 2022/10/07 13:54
 */
@Slf4j
@Component
public class YouXuanParamAdapter extends BasicParamAdapter<YouXuanReq, YouXuanRes> {

    public YouXuanParamAdapter() {
        mappingResult = YouXuanMacroTypeEnum.mappingResult();
    }

    @Override
    public YouXuanReq getRequest(BidRequest bidRequest, Slot slot) {
        YouXuanReq youXuanReq = YouXuanReq.builder()
                .id(getBidId())
                .version("2.0")
                .app(setApp(bidRequest.getApp(), bidRequest.getDevice()))
                .device(setDevice(bidRequest.getDevice()))
                .build();

        for (Imp imp : bidRequest.getImp()) {
            youXuanReq.setImp(Collections.singletonList(setImp(imp, slot)));

            youXuanReq.setBidfloor(imp.getBidfloor());
            youXuanReq.setRofit(imp.getRofit());
            youXuanReq.setImpid(imp.getId());
            youXuanReq.setTagid(imp.getTagid());

            return youXuanReq;
        }
        return null;
    }

    /**
     * 手动设置 设备实体
     *
     * @param device Device
     * @return YouXuanDeviceReq
     */
    private YouXuanDeviceReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            YouXuanDeviceReq deviceReq = YouXuanDeviceReq.builder()
                    .os(YouXuanOsTypeEnum.match(device.getOs()))
                    .osv(device.getOsv())
                    .did(device.getDid())
                    .didmd5(device.getDidmd5())
                    .oid(device.getOaid())
                    .oidmd5(device.getOaidmd5())
                    .ifa(device.getIdfa())
                    .ifamd5(device.getIdfamd5())
                    .caid(device.getCaid())
                    .caid_version(device.getCaid_version())
                    .androidid(device.getDpid())
                    .androididmd5(device.getDpidmd5())
                    .openudid(device.getOpenudid())
                    .idfv(device.getIdfv())
                    .mac(device.getMac())
                    .macidmd5(device.getMacmd5())
                    .ip(device.getIp())
                    .ua(device.getUa())
                    .connectiontype(YouXuanConnectionTypeEnum.match(device.getConnectiontype()))
                    .devicetype(YouXuanDeviceTypeEnum.match(device.getDevicetype()))
                    .make(device.getMake())
                    .model(device.getModel())
                    .brand(device.getMake())
                    .carrier(YouXuanCarrierTypeReqEnum.match(device.getCarrier()))
                    .screenheight(device.getH())
                    .screenwidth(device.getW())
                    .orientation(YouXuanOrientationEnum.match(device.getOrientation()))
                    .ppi(device.getPpi())
                    .geo(YouXuanGeoReq.builder()
                            .lat(ObjectUtil.isNotEmpty(device.getGeo()) ? ObjectUtil.isNotEmpty(device.getGeo().getLat()) ? device.getGeo().getLat() : 0.0D : 0.0D)
                            .lon(ObjectUtil.isNotEmpty(device.getGeo()) ? ObjectUtil.isNotEmpty(device.getGeo().getLon()) ? device.getGeo().getLon() : 0.0D : 0.0D)
                            .build())
                    .romversion(device.getRomv())
                    .syscompilingtime(device.getSyst())
                    .hms(device.getHmscore())
                    .boot_mark(device.getBootmark())
                    .update_mark(device.getUpdatemark())
                    .start_time_msec(device.getDevice_start_sec())
                    .update_time_nsec(device.getSystem_update_sec())
                    .birth_time(device.getSystem_init_time())
                    .hardware_model(device.getHardware_model())
                    .country(device.getCountry())
                    .local_tz_time(device.getTime_zone())
                    .device_name_md5(device.getDevice_name_md5())
                    .cpu_num(device.getCpu_num())
                    .disk_total(device.getDisk_total())
                    .mem_total(device.getMem_total())
                    .auth_status(device.getAuth_status())
                    .language(device.getLanguage())
                    .birth_time(device.getSyst())
//                    .paid()
                    .build();

            if (StringUtils.hasText(device.getSystem_update_nano_sec())) {
                deviceReq.setUpdate_time_nsec(device.getSystem_update_nano_sec());
            }
            if (StringUtils.hasText(device.getDevice_start_nano_sec())) {
                deviceReq.setStart_time_msec(device.getDevice_start_nano_sec());
            }
            return deviceReq;

        }
        return null;
    }

    /**
     * 手动设置 imp实体
     *
     * @param imp  Imp
     * @param slot Slot
     * @return YouXuanImpReq
     */
    private YouXuanImpReq setImp(Imp imp, Slot slot) {
        if (ObjectUtil.isNotEmpty(imp) && ObjectUtil.isNotEmpty(slot)) {
            YouXuanConfig config = JSON.parseObject(slot.getDspSlotExt(), YouXuanConfig.class);

            YouXuanImpReq youXuanImpReq = YouXuanImpReq.builder()
                    .id(imp.getId())
                    .tagid(slot.getDspSlotCode())
                    .bidfloor(imp.getBidfloor().doubleValue() + imp.getRofit().doubleValue())
                    .isdeeplink(true)
                    .isdownload(true)
                    .build();

            List<YouXuanAssetReq> youXuanAssetReq = new ArrayList<>();
            if (slot.getDspSlotTypeId() == 5) {
                youXuanImpReq.setVideo(YouXuanVideoReq.builder()
                        .h(config.getWidth())
                        .w(config.getHeight())
                        .type(2)
                        .minbitrate(imp.getVideo() != null ? imp.getVideo().getMinduration() : new Integer("0"))
                        .maxbitrate(imp.getVideo() != null ? imp.getVideo().getMaxduration() : new Integer("0"))
                        .mimes(imp.getMimes())
                        .build());
            } else {
                if (ObjectUtil.isNotEmpty(imp.getBanner()) && ObjectUtil.isNotEmpty(imp.getBanner().getIamount())) {
                    for (int i = 1; i <= imp.getBanner().getIamount(); i++) {
                        youXuanAssetReq.add(YouXuanAssetReq.builder()
                                .id(i)
                                .isrequired(1)
                                .img(YouXuanImgReq.builder()
                                        .type(3)
                                        .wmin(config.getWidth())
                                        .hmin(config.getHeight())
                                        .mimes(ObjectUtil.isNotEmpty(imp.getBanner()) ? imp.getBanner().getMimes() : null)
                                        .build())
                                .build());
                    }
                } else {
                    youXuanAssetReq.add(YouXuanAssetReq.builder()
                            .id(1)
                            .isrequired(1)
                            .img(YouXuanImgReq.builder()
                                    .type(3)
                                    .wmin(config.getWidth())
                                    .hmin(config.getHeight())
                                    .mimes(ObjectUtil.isNotEmpty(imp.getBanner()) ? imp.getBanner().getMimes() : null)
                                    .build())
                            .build());
                }
            }

            if (ObjectUtil.isNotEmpty(youXuanAssetReq)) {
                YouXuanNativeReq youXuanNativeReq = YouXuanNativeReq.builder()
                        .assets(youXuanAssetReq)
                        .build();
                if (slot.getDspSlotTypeId() == 2 || slot.getDspSlotTypeId() == 3) {
                    youXuanNativeReq.setLayout(501);
                } else if (slot.getDspSlotTypeId() == 1) {
                    youXuanNativeReq.setLayout(502);
                } else if (slot.getDspSlotTypeId() == 4) {
                    youXuanAssetReq.add(YouXuanAssetReq.builder()
                            .title(YouXuanTitleReq.builder()
                                    .len(50)
                                    .build())
                            .id(youXuanAssetReq.size() + 1)
                            .isrequired(1)
                            .build());

                    youXuanAssetReq.add(YouXuanAssetReq.builder()
                            .id(youXuanAssetReq.size() + 1)
                            .isrequired(1)
                            .data(YouXuanDataReq.builder()
                                    .len(100)
                                    .build()).build());
                    youXuanNativeReq.setLayout(3);
                } else if (slot.getDspSlotTypeId() == 6) {
                    youXuanNativeReq = YouXuanNativeReq.builder()
                            .assets(Collections.singletonList(YouXuanAssetReq.builder()
                                    .id(youXuanAssetReq.size() + 1)
                                    .isrequired(1)
                                    .video(YouXuanVideoExtReq.builder()
                                            .hmin(config.getWidth())
                                            .wmin(config.getHeight())
                                            .mimes(imp.getVideo() != null ? imp.getVideo().getMimes() : null)
                                            .build())
                                    .build()))
                            .layout(503)
                            .build();
                }
                youXuanImpReq.setNativex(youXuanNativeReq);
            }

            return youXuanImpReq;
        }
        return null;
    }

    /**
     * 手动设置 应用实体
     *
     * @param app    App
     * @param device Device
     * @return YouXuanAppReq
     */
    private YouXuanAppReq setApp(App app, Device device) {
        if (ObjectUtil.isNotEmpty(app) && ObjectUtil.isNotEmpty(device)) {
            return YouXuanAppReq.builder()
                    .bundle(app.getBundle())
                    .name(app.getName())
                    .version(app.getVer())
                    .appstoreversion(device.getAppstore_ver())
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(YouXuanReq req, YouXuanRes res, BidRequest bidRequest, Slot slot) {
        YouXuanBidRes ad = res.getSeatbid().getBid().get(0);
        YouXuanAdmobjectRes adm = ad.getAdmobject();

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
                .nurl(ad.getNurl())
                .build();
        if (bidResponse.getBasePrice() > (req.getBidfloor() + req.getRofit())) {
            bidResponse.setRofit(bidResponse.getBasePrice() - req.getBidfloor() - 1);
        }
        Creative creative = Creative.builder()
                .clickUrl(StringUtils.hasText(ad.getTarget()) ? ad.getTarget() : StringUtils.hasText(ad.getDownload()) ? ad.getDownload() : null)
                .deeplink(StringUtils.hasText(ad.getUniversal_link()) ? ad.getUniversal_link() : ad.getDeeplink())
                .mini_program_id(ad.getWxappid())
                .mini_program_path(ad.getWxapppath())
                .build();

        YouXuanEventsRes eventsRes = ad.getEvents();

        tracking.add(macroSubstitution(EventTypeEnum.IMP, eventsRes.getImp_urls(), YouXuanMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, eventsRes.getClick_urls(), YouXuanMacroTypeEnum.mappingResult()));


        if (StringUtils.hasText(creative.getDeeplink())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, eventsRes.getDeeplink_urls(), YouXuanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, eventsRes.getDeeplink_furls(), YouXuanMacroTypeEnum.mappingResult()));
        }

        //判断是否下载类
        if (CollectionUtil.isNotEmpty(eventsRes.getStart_dod_urls())) {
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, eventsRes.getStart_dod_urls(), YouXuanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, eventsRes.getFinish_dod_urls(), YouXuanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, eventsRes.getStart_install_urls(), YouXuanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, eventsRes.getFinish_install_urls(), YouXuanMacroTypeEnum.mappingResult()));
        }

        //判断是否视频类
        if (CollectionUtil.isNotEmpty(eventsRes.getSkip_play_urls())) {
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, eventsRes.getSkip_play_urls(), YouXuanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, eventsRes.getSkip_play_urls(), YouXuanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, eventsRes.getStart_25play_urls(), YouXuanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, eventsRes.getStart_50play_urls(), YouXuanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, eventsRes.getStart_75play_urls(), YouXuanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, eventsRes.getPause_play_urls(), YouXuanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, eventsRes.getReplay_urls(), YouXuanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, eventsRes.getMute_play_urls(), YouXuanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, eventsRes.getFinish_play_urls(), YouXuanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, eventsRes.getSkip_play_urls(), YouXuanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, eventsRes.getClose_play_urls(), YouXuanMacroTypeEnum.mappingResult()));

        }
        if (ObjectUtil.isNotEmpty(ad.getApp())) {
            YouXuanAppRes app = ad.getApp();
            creative.setAppPkg(app.getPackagex());
            creative.setAppName(app.getName());
            creative.setAppVersionCode(app.getVersion());
        }

        if (ObjectUtil.isNotEmpty(adm)) {
            if (ObjectUtil.isNotEmpty(adm.getNativex()) && ObjectUtil.isNotEmpty(adm.getNativex().getAssets())) {
                for (YouXuanAssetRes youXuanAssetRes : adm.getNativex().getAssets()) {
                    if (ObjectUtil.isNotEmpty(youXuanAssetRes.getTitle()) && StringUtils.hasText(youXuanAssetRes.getTitle().getText())) {
                        creative.setTitle(youXuanAssetRes.getTitle().getText());
                    }
                    if (ObjectUtil.isNotEmpty(youXuanAssetRes.getData()) && StringUtils.hasText(youXuanAssetRes.getData().getValue())) {
                        creative.setTextDesc(youXuanAssetRes.getData().getValue());
                    }
                    if (ObjectUtil.isNotEmpty(youXuanAssetRes.getImg()) && StringUtils.hasText(youXuanAssetRes.getImg().getUrl())) {
                        imgs.add(youXuanAssetRes.getImg().getUrl());
                        creative.setWidth(youXuanAssetRes.getImg().getW());
                        creative.setHeight(youXuanAssetRes.getImg().getH());
                    }
                    if (ObjectUtil.isNotEmpty(youXuanAssetRes.getVideo()) && StringUtils.hasText(youXuanAssetRes.getVideo().getUrl())) {
                        creative.setVideoUrl(youXuanAssetRes.getVideo().getUrl());
                    }
                }
//                if (bidResponse.getSlot().getDspSlotTypeId().equals(6)) {
//
//                } else {
//                    YouXuanAssetRes assetResImg = null;
//                    YouXuanAssetRes assetResTitle = null;
//                    YouXuanAssetRes assetResDesc = null;
//                    for (int i = 1; i <= adm.getNativex().getAssets().size(); i++) {
//                        if (i == 1) {
//                            assetResImg = adm.getNativex().getAssets().get(0);
//                        } else if (i == 2) {
//                            assetResTitle = adm.getNativex().getAssets().get(1);
//                        } else if (i == 3) {
//                            assetResDesc = adm.getNativex().getAssets().get(2);
//                        }
//                    }
//
//                    creative.setTitle(ObjectUtil.isNotEmpty(assetResTitle) ? ObjectUtil.isNotEmpty(assetResTitle.getTitle()) ? assetResTitle.getTitle().getText() : null : null);
//                    creative.setTextDesc(ObjectUtil.isNotEmpty(assetResDesc) ? ObjectUtil.isNotEmpty(assetResDesc.getData()) ? assetResDesc.getData().getValue() : null : null);
//
//                    if (ObjectUtil.isNotEmpty(assetResImg)) {
//                        YouXuanImgRes imgRes = assetResImg.getImg();
//                        YouXuanVideoExtRes videoExtRes = assetResImg.getVideo();
//                        if (ObjectUtil.isNotEmpty(imgRes)) {
//                            imgs.add(imgRes.getUrl());
//                            creative.setWidth(imgRes.getW());
//                            creative.setHeight(imgRes.getH());
//                        } else if (ObjectUtil.isNotEmpty(videoExtRes)) {
//                            creative.setVideoUrl(videoExtRes.getUrl());
//                        }
//                    }
//                }
            } else if (ObjectUtil.isNotEmpty(adm.getVideo())) {
                YouXuanVideoRes videoRes = adm.getVideo();
                creative.setVideoWidth(videoRes.getW());
                creative.setVideoHeight(videoRes.getH());
                creative.setVideoSize(videoRes.getSize());
                creative.setVideoUrl(videoRes.getUrl());
                creative.setDuration(videoRes.getDuration());
                imgs.add(videoRes.getCover());
            }
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

}
