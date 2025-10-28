package com.dezhong.adx.rtb.manager.woke;

import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Creative;
import com.dezhong.adx.rtb.bean.bid.Device;
import com.dezhong.adx.rtb.bean.bid.Geo;
import com.dezhong.adx.rtb.bean.bid.Imp;
import com.dezhong.adx.rtb.bean.bid.Track;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.woke.enums.WoKeDeviceOsEnum;
import com.dezhong.adx.rtb.manager.woke.enums.WoKeDeviceTypeEnum;
import com.dezhong.adx.rtb.manager.woke.enums.WoKeOrientationTypeEnum;
import com.dezhong.adx.rtb.manager.woke.enums.WokeMacroEnum;
import com.dezhong.adx.rtb.manager.woke.req.WoKeReq;
import com.dezhong.adx.rtb.manager.woke.res.WoKeRes;
import com.dezhong.adx.rtb.manager.woke.res.bean.AppInfoResBean;
import com.dezhong.adx.rtb.manager.woke.res.bean.TrackingEventResBean;
import com.dezhong.adx.rtb.manager.woke.res.bean.VideoResBean;
import com.dezhong.adx.rtb.manager.woke.res.bean.WoKeResBean;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @author by wenfang.shen on 2022/10/31
 */
@Slf4j
@Component
public class WoKeParamAdapter extends BasicParamAdapter<WoKeReq, WoKeRes> {

    public WoKeParamAdapter() {
        mappingResult = WokeMacroEnum.mappingResult();
    }

    @Override
    public WoKeReq getRequest(BidRequest bidRequest, Slot slot) {
        Imp imp = bidRequest.getImp().get(0);
        Device device = bidRequest.getDevice();


        WoKeReq woKeReq = WoKeReq.builder()
                .apiVersion("1.6")
                .pid(slot.getDspSlotCode())
                .secure(1)
                .device_type(WoKeDeviceTypeEnum.match(device.getDevicetype()))
                .device_os(WoKeDeviceOsEnum.match(device.getOs()))
                .device_type_os(device.getOsv())
                .device_ios_openudid(device.getOpenudid())
                .device_adid(device.getDpid())
                .device_oaid(device.getOaid())
                .device_oaid_enc("0")
                .device_imei(device.getDid())
                .device_imei_enc("0")
                .device_ios_idfa(device.getIdfa())
                .device_ios_idfa_enc("0")
                .device_ios_idfv(device.getIdfv())
                .device_ios_idfv_enc("0")
                .device_mac(StringUtils.hasText(device.getMac()) ? device.getMac() : "02:00:00:00:00:00")
                .device_serial(device.getSerialno())
                .device_imsinum(device.getImsi())
                .device_density(Objects.nonNull(device.getPpi()) ? device.getPpi().toString() : "0")
                .device_imsi(Objects.nonNull(device.getCarrier()) ? device.getCarrier().getIndex().toString() : "")
                .device_network(Objects.nonNull(device.getConnectiontype()) ? device.getConnectiontype().getIndex().toString() : "")
                .device_ip(device.getIp())
                .device_ua(device.getUa())
                .device_dpi(Objects.nonNull(device.getDip()) ? device.getDip().toString() : "0")
                .device_width(Objects.nonNull(device.getW()) ? device.getW().toString() : "")
                .device_height(Objects.nonNull(device.getH()) ? device.getH().toString() : "")
                .device_orientation(WoKeOrientationTypeEnum.match(device.getOrientation()))
                .device_vendor(device.getMake())
                .device_brand(device.getMake())
                .device_model(device.getModel())
                .device_lan("zh-CN")
                .device_isroot("0")
                .device_bootMark(device.getBootmark())
                .device_updateMark(device.getUpdatemark())
                .hmscore(device.getHmscore())
                .appstoreVer(device.getAppstore_ver())
                .sys_compilingTime(device.getSyst())
                .physical_memory_byte(Objects.nonNull(device.getMem_total()) ? device.getMem_total().toString() : "")
                .harddisk_size_byte(Objects.nonNull(device.getDisk_total()) ? device.getDisk_total().toString() : "")
                .country("CN")
                .build();

        if (Objects.nonNull(device.getGeo())) {
            Geo geo = device.getGeo();
            woKeReq.setDevice_geo_lon(Objects.nonNull(geo.getLon()) ? geo.getLon().toString() : "");
            woKeReq.setDevice_geo_lat(Objects.nonNull(geo.getLat()) ? geo.getLat().toString() : "");
        }


        woKeReq.setImpid(imp.getId());
        woKeReq.setTagid(imp.getTagid());
        woKeReq.setBidfloor(imp.getBidfloor());
        woKeReq.setRofit(imp.getRofit());
        return woKeReq;
    }

    @Override
    public BidResponse getResponse(WoKeReq req, WoKeRes res, BidRequest bidRequest, Slot slot) {
        WoKeResBean ad = res.getRes();

        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .impid(req.getImpid())
                .tagid(slot.getSlotId())
                .slot(slot)
                .build();

        Integer w = Objects.nonNull(ad.getW()) ? Integer.parseInt(ad.getW()) : null;
        Integer h = Objects.nonNull(ad.getH()) ? Integer.parseInt(ad.getH()) : null;
        Creative creative = Creative.builder()
                .deeplink(ad.getDeeplink_url())
                .clickUrl(ad.getLanding_url())
                .imgUrl(ad.getImage_urls())
                .width(w)
                .height(h)
                .title(ad.getTitle())
                .logoUrl(ad.getIcon_url())
                .build();

        if (Objects.nonNull(ad.getApp_info())) {
            AppInfoResBean app = ad.getApp_info();
            creative.setAppVersionCode(Objects.nonNull(app.getApp_version_code()) ? app.getApp_version_code().toString() : null)
                    .setAppVersionName(app.getApp_version_name())
                    .setAppPublisher(app.getApp_author())
                    .setAppUserRights(app.getApp_permission_url())
                    .setAppPrivacyAgreement(app.getApp_privacy_url())
            ;
        }

        boolean videoNotNull = false;
        VideoResBean video = ad.getVideo();
        if (Objects.nonNull(video)) {
            creative.setImgUrl(CollectionUtils.isEmpty(ad.getImage_urls()) ? Collections.singletonList(video.getCover_src()) : ad.getImage_urls())
                    .setVideoUrl(video.getSrc())
                    .setVideoSize(Objects.nonNull(video.getSize()) ? video.getSize().longValue() : null)
                    .setDuration(video.getDuration())
                    .setVideoWidth(w)
                    .setVideoHeight(h)
            ;
            videoNotNull = true;
        }

        List<Track> tracking = new ArrayList<>();
        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getShow_urls(), WokeMacroEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClick_urls(), WokeMacroEnum.mappingResult()));

        if (StringUtils.hasText(ad.getDeeplink_url())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDpl_succ_urls(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getDn_start_urls(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getDn_succ_urls(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getInst_start_urls(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getInst_succ_urls(), WokeMacroEnum.mappingResult()));
        }

        if (videoNotNull) {
            TrackingEventResBean videoTracking = video.getTracking_event();
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, videoTracking.getStart(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, videoTracking.getComplete(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, videoTracking.getCloseLinear(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, videoTracking.getSkip(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, videoTracking.getMute(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, videoTracking.getUnmute(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, videoTracking.getPause(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, videoTracking.getResume(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, videoTracking.getFullscreen(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNFULL, videoTracking.getExitFullscreen(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, videoTracking.getFirstQuartile(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, videoTracking.getMidPoint(), WokeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, videoTracking.getThirdQuartile(), WokeMacroEnum.mappingResult()));
        }

        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
