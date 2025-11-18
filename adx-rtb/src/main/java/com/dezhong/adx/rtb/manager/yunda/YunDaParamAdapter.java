package com.dezhong.adx.rtb.manager.yunda;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.yunda.enums.*;
import com.dezhong.adx.rtb.manager.yunda.req.YunDaReq;
import com.dezhong.adx.rtb.manager.yunda.req.bean.YunDaAppReq;
import com.dezhong.adx.rtb.manager.yunda.req.bean.YunDaDeviceReq;
import com.dezhong.adx.rtb.manager.yunda.req.bean.YunDaGeoReq;
import com.dezhong.adx.rtb.manager.yunda.res.YunDaRes;
import com.dezhong.adx.rtb.manager.yunda.res.bean.YunDaAdRes;
import com.dezhong.adx.rtb.manager.yunda.res.bean.YunDaCreativeRes;
import com.dezhong.adx.rtb.manager.yunda.res.bean.YunDaVideoRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author by szl on 2023/5/8 11:07.
 */
@Component
public class YunDaParamAdapter extends BasicParamAdapter<YunDaReq, YunDaRes> {
    public YunDaParamAdapter() {mappingResult = YunDaMacroTypeEnum.mappingResult();}

    @Override
    public YunDaReq getRequest(BidRequest bidRequest, Slot slot) {
        YunDaReq yunDaReq = YunDaReq.builder()
                .requestId(getBidId())
                .placeId(slot.getDspSlotCode())
                .device(setDevice(bidRequest.getDevice()))
                .app(setApp(bidRequest.getApp(), slot))
                .timeout(350)
                .build();

        for (Imp imp : bidRequest.getImp()) {
            if (imp.getBidfloor() > 0) {
                Integer price = imp.getBidfloor() + imp.getRofit();
                yunDaReq.setPrice(price.toString());
                yunDaReq.setPrice("1");
            }else {
                yunDaReq.setPrice("0");
            }

            yunDaReq.setBidfloor(imp.getBidfloor());
            yunDaReq.setRofit(imp.getRofit());
            yunDaReq.setImpid(imp.getId());
            yunDaReq.setTagid(imp.getTagid());
            return yunDaReq;
        }
        return null;
    }

    public static void main(String[] args) {
        Integer aa = 1;
        Integer bb = 1;
        System.out.println(aa + bb.toString());
    }

    /**
     * 手动设置 app 实体
     *
     * @param app  App
     * @param slot Slot
     * @return YunDaAppReq
     */
    private YunDaAppReq setApp(App app, Slot slot) {
        if (ObjectUtil.isNotEmpty(app) && ObjectUtil.isNotEmpty(slot)) {
            return YunDaAppReq.builder()
                    .id(slot.getDspSlotExt())
                    .bundle(app.getBundle())
                    .name(app.getName())
                    .version(app.getVer())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 device 实体
     *
     * @param device Device
     * @return YunDaDeviceReq
     */
    private YunDaDeviceReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return YunDaDeviceReq.builder()
                    .ua(device.getUa())
                    .os(YunDaOsTypeEnum.match(device.getOs()))
                    .osv(device.getOsv())
                    .devicetype(YunDaDeviceTypeEnum.match(device.getDevicetype()))
                    .connectiontype(YunDaConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .carrier(YunDaCarrierTypeReqEnum.match(device.getCarrier()))
                    .orientation(YunDaOrientationEnum.match(device.getOrientation()))
                    .sh(device.getH())
                    .sw(device.getW())
                    .brand(device.getMake())
                    .model(device.getModel())
                    .density(ObjectUtil.isNotEmpty(device.getDip()) ? device.getDip().floatValue() : null)
                    .imei(device.getDid())
                    .oaid(device.getOaid())
                    .androidid(device.getDpid())
                    .idfa(device.getIdfa())
                    .idfv(device.getIdfv())
                    .mac(device.getMac())
                    .geo(YunDaGeoReq.builder()
                            .lat(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                            .lon(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                            .build())
                    .ip(device.getIp())
                    .verCodeOfHms(device.getHmscore())
                    .boot_mark(device.getBootmark())
                    .update_mark(device.getUpdatemark())
                    .mark(device.getMake())
                    .device_start_sec(device.getDevice_start_sec())
                    .country(device.getCountry())
                    .language(device.getLanguage())
                    .device_name_md5(device.getDevice_name_md5())
                    .hardware_machine(device.getHardware_machine())
                    .hardware_model(device.getHardware_model())
                    .physical_memory_byte(ObjectUtil.isNotEmpty(device.getMem_total()) ? device.getMem_total().toString() : null)
                    .harddisk_size_byte(ObjectUtil.isNotEmpty(device.getDisk_total()) ? device.getDisk_total().toString() : null)
                    .system_update_sec(device.getSystem_update_sec())
                    .time_zone(device.getTime_zone())
                    .ppi(device.getPpi())
                    .idfamd5(device.getIdfamd5())
                    .oaidmd5(device.getOaidmd5())
                    .imeimd5(device.getDidmd5())
                    .androididmd5(device.getDpidmd5())
                    .api_level(device.getOsl())
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(YunDaReq req, YunDaRes res, BidRequest bidRequest, Slot slot) {
        YunDaAdRes ad = res.getAds().get(0);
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
                .basePrice(ObjectUtil.isNotEmpty(res.getPrice()) ? res.getPrice().intValue() : 0)
                .nurls(ad.getNotice_success_urls())
                .build();

        Creative creative = Creative.builder()
                .clickUrl(StringUtils.hasText(ad.getLanding_page()) ? ad.getLanding_page() : StringUtils.hasText(ad.getDownload_url()) ? ad.getDownload_url() : null)
                .deeplink(ad.getDeeplink_url())
                .build();

        if (StringUtils.hasText(ad.getApp_package())){
            creative.setAppPkg(ad.getApp_package());
            creative.setAppName(ad.getApp_name());
            creative.setMini_program_id(ad.getWx_mini_pro_id());
            creative.setMini_program_path(ad.getWx_mini_pro_path());
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImp_notice_urls(), YunDaMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClick_notice_urls(), YunDaMacroTypeEnum.mappingResult()));

        tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDpsuccess_notice_urls(), YunDaMacroTypeEnum.mappingResult()));

        if (StringUtils.hasText(creative.getAppPkg())){
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getDownload_start_notice_urls(), YunDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getDownload_end_notice_urls(), YunDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getInstall_start_notice_urls(), YunDaMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getInstall_end_notice_urls(), YunDaMacroTypeEnum.mappingResult()));
        }

        if (ObjectUtil.isNotEmpty(ad.getCreative())){
            YunDaCreativeRes creativeRes = ad.getCreative();
            creative.setTitle(creativeRes.getTitle());
            creative.setTextDesc(creativeRes.getDesc());

            if (CollectionUtil.isNotEmpty(creativeRes.getImgs())){
                creativeRes.getImgs().forEach(info -> {
                    imgs.add(info.getUrl());
                    creative.setWidth(info.getWidth());
                    creative.setHeight(info.getHeight());
                });
            }
            if (ObjectUtil.isNotEmpty(creativeRes.getVideo())){
                YunDaVideoRes videoRes = creativeRes.getVideo();
                creative.setVideoUrl(videoRes.getVideo_url());
                creative.setVideoWidth(videoRes.getWidth());
                creative.setVideoHeight(videoRes.getHeight());
                creative.setDuration(videoRes.getDuration());
                if (ObjectUtil.isNotEmpty(videoRes.getCover())){
                    imgs.add(videoRes.getCover().getUrl());
                }

                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, ad.getVideo_start_notice_urls(), YunDaMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, ad.getVideo_first_quartile_notice_urls(), YunDaMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, ad.getVideo_midpoint_notice_urls(), YunDaMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, ad.getVideo_third_quartile_notice_urls(), YunDaMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, ad.getVideo_pause_notice_urls(), YunDaMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, ad.getVideo_continue_notice_urls(), YunDaMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, ad.getVideo_fullscreen_notice_urls(), YunDaMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, ad.getVideo_skip_notice_urls(), YunDaMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, ad.getVideo_mute_notice_urls(), YunDaMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, ad.getVideo_end_notice_urls(), YunDaMacroTypeEnum.mappingResult()));
            }
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
