package com.dezhong.adx.rtb.manager.ruidifuer;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.App;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Creative;
import com.dezhong.adx.rtb.bean.bid.Device;
import com.dezhong.adx.rtb.bean.bid.Geo;
import com.dezhong.adx.rtb.bean.bid.Imp;
import com.dezhong.adx.rtb.bean.bid.Track;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.ruidifuer.enums.RuiDiFuErConnectionTypeEnum;
import com.dezhong.adx.rtb.manager.ruidifuer.enums.RuiDiFuErDeviceTypeEnum;
import com.dezhong.adx.rtb.manager.ruidifuer.enums.RuiDiFuErMacroEnum;
import com.dezhong.adx.rtb.manager.ruidifuer.enums.RuiDiFuErOperatorTypeEnum;
import com.dezhong.adx.rtb.manager.ruidifuer.enums.RuiDiFuErOrientationEnum;
import com.dezhong.adx.rtb.manager.ruidifuer.enums.RuiDiFuErOsTypeEnum;
import com.dezhong.adx.rtb.manager.ruidifuer.req.RuiDiFuErReq;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErAdslotReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErAdslotSizeReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErApiVersionReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErAppReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErAppVersionReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErDeviceReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErGpsReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErNetworkReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErOsVersionReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErScreenSizeReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErUdidReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErWifiReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.res.RuiDiFuErRes;
import com.dezhong.adx.rtb.manager.ruidifuer.res.bean.RuiDiFuErAdResBean;
import com.dezhong.adx.rtb.manager.ruidifuer.res.bean.RuiDiFuErAdTrackingResBean;
import com.dezhong.adx.rtb.manager.ruidifuer.res.bean.RuiDiFuErVideoTrackerResBean;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Slf4j
@Component
public class RuiDiFuErParamAdapter extends BasicParamAdapter<RuiDiFuErReq, RuiDiFuErRes> {

    public RuiDiFuErParamAdapter() {
        mappingResult = RuiDiFuErMacroEnum.mappingResult();
    }

    @Override
    public RuiDiFuErReq getRequest(BidRequest bidRequest, Slot slot) {
        Imp imp = bidRequest.getImp().get(0);
        App app = bidRequest.getApp();
        Device device = bidRequest.getDevice();

        // 设置adslot、app
        RuiDiFuErAdslotReqBean ruiDiFuErAdslotReqBean = RuiDiFuErAdslotReqBean.builder().adslot_id(slot.getDspSlotCode()).build();
        RuiDiFuErAppReqBean ruiDiFuErAppReqBean = RuiDiFuErAppReqBean.builder().app_package(app.getBundle()).app_version(RuiDiFuErAppVersionReqBean.builder().major(3).minor(1).micro(0).build()).build();
        if (StringUtils.hasText(slot.getDspSlotExt())) {
            RuiDiFuErDspSlotExtConfig config = JSON.parseObject(slot.getDspSlotExt(), RuiDiFuErDspSlotExtConfig.class);

            Integer width = imp.getW() > 0 ? imp.getW() : device.getW();
            Integer height = imp.getH() > 0 ? imp.getH() : device.getH();
            ruiDiFuErAdslotReqBean.setAdslot_size(RuiDiFuErAdslotSizeReqBean.builder().width(width).height(height).build());
            ruiDiFuErAppReqBean.setApp_id(config.getAppId());
        }

        RuiDiFuErReq ruiDiFuErReq = RuiDiFuErReq.builder()
                .request_id(getBidId())
                .adslot(ruiDiFuErAdslotReqBean)
                .api_version(buildApiVersion())
                .app(ruiDiFuErAppReqBean)
                .device(buidlDevice(device))
                .network(buildNetwork(device))
                .wifi(RuiDiFuErWifiReqBean.builder().ap_mac(device.getMac()).ap_name(device.getSsid()).build())
                .support_deeplink(true)
                .build();

        Geo geo = device.getGeo();
        if (Objects.nonNull(geo)) {
            ruiDiFuErReq.setGps(
                    RuiDiFuErGpsReqBean.builder().longitude(geo.getLon()).latitude(geo.getLat()).build());
        }

        ruiDiFuErReq.setImpid(imp.getId());
        ruiDiFuErReq.setTagid(imp.getTagid());
        ruiDiFuErReq.setBidfloor(imp.getBidfloor());
        ruiDiFuErReq.setRofit(imp.getRofit());
        return ruiDiFuErReq;
    }

    @Override
    public BidResponse getResponse(RuiDiFuErReq req, RuiDiFuErRes res, BidRequest bidRequest, Slot slot) {
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .impid(req.getImpid())
                .tagid(slot.getSlotId())
                .slot(slot)
                .build();

        RuiDiFuErAdResBean adResBean = res.getAds().get(0);

        Creative creative = Creative.builder()
                .deeplink(adResBean.getDeeplink_url())
                .clickUrl(adResBean.getLink_url())
                .imgUrl(adResBean.getImage_src())
                .width(adResBean.getMaterial_width())
                .height(adResBean.getMaterial_height())
                .title(adResBean.getAd_title())
                .textDesc(adResBean.getDescription())
                .logoUrl(CollectionUtils.isEmpty(adResBean.getIcon_src()) ? null : adResBean.getIcon_src().get(0))
                .appPkg(adResBean.getApp_package())
                .build();

        List<Track> tracking = new ArrayList<>();
        RuiDiFuErAdTrackingResBean trackingResBean = adResBean.getAd_tracking();
        //上报-展示｜点击
        tracking.add(macroSubstitution(EventTypeEnum.IMP, trackingResBean.getAd_exposure_url(), RuiDiFuErMacroEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, trackingResBean.getAd_click_url(), RuiDiFuErMacroEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLOSE, trackingResBean.getAd_close_url(), RuiDiFuErMacroEnum.mappingResult()));

        //上报-DP
        if (StringUtils.hasText(adResBean.getDeeplink_url())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, trackingResBean.getDp_success_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, trackingResBean.getDp_fail_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, trackingResBean.getApp_ad_download_begin_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, trackingResBean.getApp_ad_download_finish_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, trackingResBean.getApp_ad_install_begin_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, trackingResBean.getApp_ad_install_finish_url(), RuiDiFuErMacroEnum.mappingResult()));
        }

        // 上报-视频
        if (StringUtils.hasText(adResBean.getVideo_url())) {
            creative.setVideoUrl(adResBean.getVideo_url());
            creative.setDuration(adResBean.getVideo_duration());
            creative.setVideoWidth(adResBean.getMaterial_width());
            creative.setVideoHeight(adResBean.getMaterial_height());

            RuiDiFuErVideoTrackerResBean videoTracker = trackingResBean.getVideo_tracker();
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, videoTracker.getVideo_start_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, videoTracker.getVideo_end_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLICK, videoTracker.getStart_card_click_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, trackingResBean.getAd_close_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, videoTracker.getMute_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, videoTracker.getUnmute_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, videoTracker.getVideo_pause_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, videoTracker.getVideo_resume_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, videoTracker.getFullscreen_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNFULL, videoTracker.getUnfullscren_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_SUCCESS, videoTracker.getLoaded_url(), RuiDiFuErMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_FAIL, videoTracker.getLoaded_url(), RuiDiFuErMacroEnum.mappingResult()));
        }

        bidResponse.setCreative(creative);
        bidResponse.setTracking(tracking);
        return bidResponse;
    }


    private RuiDiFuErApiVersionReqBean buildApiVersion() {
        return RuiDiFuErApiVersionReqBean.builder()
                .major(2)
                .minor(0)
                .micro(0)
                .build();
    }

    private RuiDiFuErOsVersionReqBean buildOsVersion(String osv){
        if (!StringUtils.hasText(osv)) {
            return null;
        }
        if (!osv.contains(".")){
            return RuiDiFuErOsVersionReqBean.builder().major(Integer.parseInt(osv)).minor(0).micro(0).build();
        }
        // osv 分割
        String osvTrim = osv.trim();
        String[] split = osvTrim.split(".");
        int osvLength = split.length;
        if (osvLength == 1){
            return RuiDiFuErOsVersionReqBean.builder().major(Integer.parseInt(split[0])).minor(0).micro(0).build();
        }
        if (osvLength == 2){
            return RuiDiFuErOsVersionReqBean.builder().major(Integer.parseInt(split[0])).minor(Integer.parseInt(split[1])).micro(0).build();
        }
        if (osvLength == 3){
            return RuiDiFuErOsVersionReqBean.builder().major(Integer.parseInt(split[0])).minor(Integer.parseInt(split[1])).micro(Integer.parseInt(split[2])).build();
        }
        return null;
    }


    private RuiDiFuErDeviceReqBean buidlDevice(Device device) {
        // 设置device
        RuiDiFuErUdidReqBean ruiDiFuErUdidReqBean = RuiDiFuErUdidReqBean.builder()
                .imei(device.getDid())
                .oaid(device.getOaid())
                .imsi(device.getImsi())
                .android_id(device.getDpid())
                .mac(device.getMac())
                .idfa(device.getIdfa())
                .idfv(device.getIdfv())
                .openudid(device.getOpenudid())
                .serial_number(device.getSerialno())
                .idfa_md5(device.getIdfamd5())
                .imei_md5(device.getDidmd5())
                .androidid_md5(device.getDpidmd5())
                .mac_md5(device.getMacmd5())
                .caid(device.getCaid())
                .build();

        return RuiDiFuErDeviceReqBean.builder()
                .device_type(RuiDiFuErDeviceTypeEnum.match(device.getDevicetype()))
                .os_type(RuiDiFuErOsTypeEnum.match(device.getOs()))
                .os_version(buildOsVersion(device.getOsv()))
                .vendor(device.getMake())
                .brand(device.getMake())
                .model(device.getModel())
                .screen_size(RuiDiFuErScreenSizeReqBean.builder().width(device.getW()).height(device.getH()).build())
                .user_agent(device.getUa())
                .orientation(RuiDiFuErOrientationEnum.match(device.getOrientation()))
                .udid(ruiDiFuErUdidReqBean)
                .ppi(device.getPpi())
                .rom_version(device.getRomv())
                .sys_compiling_tim(StringUtils.hasText(device.getSyst()) ? Long.parseLong(device.getSyst()) : null)
                .referer(device.getReferer())
                .country("CN")
                .language("zh")
                .timezone("ai")
                .mem_total(device.getMem_total())
                .disk_total(device.getDisk_total())
                .auth_status(3)
                .cpu_num(device.getCpu_num())
                .battery_status("Unkow")
                .hwv(device.getOsv())
                .api_level(device.getOsl())
                .storever(device.getAppstore_ver())
                .hmsver(device.getHmscore())
                .boot_mark(device.getBootmark())
                .update_mark(device.getUpdatemark())
                .build();
    }

    private RuiDiFuErNetworkReqBean buildNetwork(Device device) {
        return RuiDiFuErNetworkReqBean.builder()
                .ipv4(device.getIp())
                .connection_type(RuiDiFuErConnectionTypeEnum.match(device.getConnectiontype()))
                .operator_type(RuiDiFuErOperatorTypeEnum.match(device.getCarrier()))
                .build();
    }
}
