package com.dezhong.adx.rtb.manager.xzwx;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.xzwx.enums.*;
import com.dezhong.adx.rtb.manager.xzwx.req.XzwxReq;
import com.dezhong.adx.rtb.manager.xzwx.req.bean.*;
import com.dezhong.adx.rtb.manager.xzwx.res.XzwxRes;
import com.dezhong.adx.rtb.manager.xzwx.res.bean.XzwxAdsRes;
import com.dezhong.adx.rtb.manager.xzwx.res.bean.XzwxClickRes;
import com.dezhong.adx.rtb.manager.xzwx.res.bean.XzwxVideoRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @author by szl on 2023/10/16 12:20.
 */
@Component
public class XzwxParamAdapter extends BasicParamAdapter<XzwxReq, XzwxRes> {
    public XzwxParamAdapter(){mappingResult = XzwxMacroTypeEnum.mappingResult();}

    @Override
    public XzwxReq getRequest(BidRequest bidRequest, Slot slot) {
        if (ObjectUtil.isEmpty(bidRequest.getDevice())) {
            return null;
        }
        Device device = bidRequest.getDevice();
        App app = bidRequest.getApp();
        XzwxReq xzwxReq = XzwxReq.builder()
                .request_id(getBidId())
                .version("1.0")
                .os(XzwxOsTypeEnum.match(device.getOs()))
                .ad_space_id(slot.getDspSlotCode())
                .ad_space_type(setAdSpaceType(slot.getDspSlotTypeId()))
                .request_time(String.valueOf(System.currentTimeMillis()))
                .app_id(slot.getDspSlotExt())
                .app_package(app.getBundle())
                .app_name(app.getName())
                .app_version(app.getVer())
                .adDevice(setXzwxAdDeviceReq(device))
                .adDeviceUdid(setXzwxAdDeviceUdid(device))
                .adNetwork(setXzwxAdNetworkReq(device))
                .geo(setXzwxGeoReq(device))
                .build();
        for (Imp imp : bidRequest.getImp()) {
            xzwxReq.setImp(Collections.singletonList(setImp(imp)));
            xzwxReq.setWidth(ObjectUtil.isNotEmpty(imp.getW()) ? imp.getW() : 1080);
            xzwxReq.setHeight(ObjectUtil.isNotEmpty(imp.getH()) ? imp.getH() : 720);
            xzwxReq.setBidfloor(imp.getBidfloor());
            xzwxReq.setRofit(imp.getRofit());
            xzwxReq.setImpid(imp.getId());
            xzwxReq.setTagid(imp.getTagid());
            return xzwxReq;
        }
        return null;
    }

    private XzwxGeoReq setXzwxGeoReq(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return XzwxGeoReq.builder()
                    .lat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00")
                    .lon(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00")
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 device 实体
     *
     * @param device Device
     * @return XzwxAdNetworkReq
     */
    private XzwxAdNetworkReq setXzwxAdNetworkReq(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return XzwxAdNetworkReq.builder()
                    .ipv4(device.getIp())
                    .connection_type(XzwxConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .operator_type(XzwxCarrierTypeReqEnum.match(device.getCarrier()))
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 Device 实体
     *
     * @param device Device
     * @return XzwxAdDeviceUdidReq
     */
    private XzwxAdDeviceUdidReq setXzwxAdDeviceUdid(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return XzwxAdDeviceUdidReq.builder()
                    .imei(device.getDid())
                    .imei_md5(device.getDidmd5())
                    .android_id(device.getDpid())
                    .androidid_md5(device.getDpidmd5())
                    .oaid(device.getOaid())
                    .oaid_md5(device.getOaidmd5())
                    .mac(device.getMac())
                    .mac_md5(device.getMacmd5())
                    .imsi(device.getImsi())
                    .idfa(device.getIdfa())
                    .idfa_md5(device.getIdfamd5())
                    .idfv(device.getIdfv())
                    .openudid(device.getOpenudid())
                    .os_update_time(StringUtils.hasText(device.getSystem_update_sec()) ? Integer.parseInt(device.getSystem_update_sec()) / 60 : null)
                    .hw_model(device.getHardware_model())
                    .hw_name(device.getHardware_machine())
                    .sys_memory(device.getMem_total())
                    .sys_disk_size(device.getDisk_total())
                    .rom_version(device.getRomv())
                    .sys_compiling_time(StringUtils.hasText(device.getSyst()) ? Long.parseLong(device.getSyst()) : null)
                    .update_mark(device.getUpdatemark())
                    .boot_mark(device.getBootmark())
                    .caid(device.getCaid())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 device 实体
     *
     * @param device Device
     * @return XzwxAdDeviceReq
     */
    private XzwxAdDeviceReq setXzwxAdDeviceReq(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return XzwxAdDeviceReq.builder()
                    .device_type(XzwxDeviceTypeEnum.match(device.getDevicetype()))
                    .os_version(device.getOsv())
                    .vendor(device.getMake())
                    .brand(device.getMake())
                    .model(device.getModel())
                    .model_type(device.getModel())
                    .screen_height(device.getH())
                    .screen_width(device.getW())
                    .ua(device.getUa())
                    .sys_ua(device.getUa())
                    .ppi(ObjectUtil.isNotEmpty(device.getPpi()) ? device.getPpi() : 1)
                    .dpi(ObjectUtil.isNotEmpty(device.getDip()) ? device.getDip().toString() : "1")
                    .orientation(XzwxOrientationEnum.match(device.getOrientation()))
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 imp 实体
     *
     * @param imp Imp
     * @return XzwxImpReq
     */
    private XzwxImpReq setImp(Imp imp) {
        if (ObjectUtil.isNotEmpty(imp)) {
            return XzwxImpReq.builder()
                    .id(imp.getId())
                    .bid_floor(imp.getBidfloor() + imp.getRofit())
                    .build();
        }
        return null;
    }

    /**
     * 手动适配 广告类型
     *
     * @param slotType Integer
     * @return Integer
     */
    private Integer setAdSpaceType(Integer slotType) {
        switch (slotType) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            default:
                return 6;
        }
    }


    @Override
    public BidResponse getResponse(XzwxReq req, XzwxRes res, BidRequest bidRequest, Slot slot) {
        XzwxAdsRes ad = res.getData().getAds().get(0);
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
                .basePrice(ad.getPrice())
                .build();

        Creative creative = Creative.builder()
                .title(ad.getTitle())
                .textDesc(ad.getDescription())
                .appPkg(ad.getApp_package())
                .appName(ad.getApp_name())
                .clickUrl(StringUtils.hasText(ad.getClick_url()) ? ad.getClick_url() : StringUtils.hasText(ad.getLdp_url()) ? ad.getLdp_url() : null)
                .deeplink(ad.getDeeplink_url())
                .build();

        if (CollectionUtil.isNotEmpty(ad.getImage_src())){
            imgs.addAll(ad.getImage_src());
        }

        if (ObjectUtil.isNotEmpty(ad.getVideo()) && StringUtils.hasText(ad.getVideo().getVideo_url())){
            XzwxVideoRes videoRes = ad.getVideo();
            creative.setVideoUrl(videoRes.getVideo_url());
            imgs.add(videoRes.getVideo_img());
            creative.setVideoWidth(videoRes.getVideo_img_width());
            creative.setVideoHeight(videoRes.getVideo_img_height());
            creative.setDuration(videoRes.getVideo_duration());
        }

        if (ObjectUtil.isNotEmpty(ad.getClick())){
            XzwxClickRes clickRes = ad.getClick();

            tracking.add(macroSubstitution(EventTypeEnum.IMP, clickRes.getReport_impress(), XzwxMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.CLICK, clickRes.getReport_click(), XzwxMacroTypeEnum.mappingResult()));

            if (StringUtils.hasText(creative.getDeeplink())){
                tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, clickRes.getReport_deeplink_success(), XzwxMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, clickRes.getReport_deeplink_fail(), XzwxMacroTypeEnum.mappingResult()));
            }

            if (StringUtils.hasText(creative.getAppPkg())){
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, clickRes.getReport_startdown(), XzwxMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, clickRes.getReport_downsucc(), XzwxMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, clickRes.getReport_startinstall(), XzwxMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, clickRes.getReport_installsucc(), XzwxMacroTypeEnum.mappingResult()));
            }

            if (StringUtils.hasText(creative.getVideoUrl())){
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, clickRes.getReport_video_mute(), XzwxMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, clickRes.getReport_video_unmute(), XzwxMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, clickRes.getReport_video_close(), XzwxMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_SUCCESS, clickRes.getReport_video_load(), XzwxMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_FAIL, clickRes.getReport_video_load_fail(), XzwxMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, clickRes.getReport_video_play(), XzwxMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, clickRes.getReport_video_pause(), XzwxMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, clickRes.getReport_video_fullscreen(), XzwxMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNFULL, clickRes.getReport_video_unfullscreen(), XzwxMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, clickRes.getReport_video_complete(), XzwxMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, clickRes.getReport_video_skip(), XzwxMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLICK, clickRes.getReport_video_click(), XzwxMacroTypeEnum.mappingResult()));
            }
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
