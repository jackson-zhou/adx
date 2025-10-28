package com.dezhong.adx.rtb.manager.yunxi;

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
import com.dezhong.adx.rtb.manager.yunxi.enums.YunXiConnectionTypeEnum;
import com.dezhong.adx.rtb.manager.yunxi.enums.YunXiDeviceTypeEnum;
import com.dezhong.adx.rtb.manager.yunxi.enums.YunXiMacroEnum;
import com.dezhong.adx.rtb.manager.yunxi.enums.YunXiMncEnum;
import com.dezhong.adx.rtb.manager.yunxi.enums.YunXiOsEnum;
import com.dezhong.adx.rtb.manager.yunxi.req.YunXiReq;
import com.dezhong.adx.rtb.manager.yunxi.res.YunXiRes;
import com.dezhong.adx.rtb.manager.yunxi.res.bean.YunXiAdResBean;
import com.dezhong.adx.rtb.manager.yunxi.res.bean.YunXiImageResBean;
import com.dezhong.adx.rtb.manager.yunxi.res.bean.YunXiNativeResBean;
import com.dezhong.adx.rtb.manager.yunxi.res.bean.YunXiVideoReqBean;
import com.dezhong.adx.rtb.manager.yunxi.res.bean.YunXiVideoTrackResBean;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @author by wenfang.shen on 2022/10/27
 */
@Slf4j
@Component
public class YunXiParamAdapter extends BasicParamAdapter<YunXiReq, YunXiRes> {

    public YunXiParamAdapter() {
        mappingResult = YunXiMacroEnum.mappingResult();
    }

    @Override
    public YunXiReq getRequest(BidRequest bidRequest, Slot slot) {
        Imp imp = bidRequest.getImp().get(0);
        App app = bidRequest.getApp();
        Device device = bidRequest.getDevice();

        String dspSlotExt = slot.getDspSlotExt();
        YunXiDspSlotExtConfig yunXiDspSlotExtConfig = JSON.parseObject(dspSlotExt, YunXiDspSlotExtConfig.class);
        Integer w = Objects.nonNull(imp.getW()) && imp.getW() > 0 ? imp.getW() : yunXiDspSlotExtConfig.getWidth();
        Integer h = Objects.nonNull(imp.getH()) && imp.getH() > 0 ? imp.getH() : yunXiDspSlotExtConfig.getHeight();
        YunXiReq yunXiReq = YunXiReq.builder()
                .ver(100)
                .slotcode(slot.getDspSlotCode())
                .reqid(getBidId())
                .w(w)
                .h(h)
                .app_name(app.getName())
                .bundle(app.getBundle())
                .ua(device.getUa())
                .app_version(Objects.nonNull(app.getVer()) ? app.getVer() : "")
                .device_type(YunXiDeviceTypeEnum.match(device.getDevicetype()))
                .make(device.getMake())
                .model(device.getModel())
                .os(YunXiOsEnum.match(device.getOs()))
                .osv(device.getOsv())
                .sh(device.getH())
                .sw(device.getW())
                .ppi(device.getPpi())
                .dpi(Objects.nonNull(device.getDip()) ? device.getDip().intValue() : null)
                .language("zh-CN")
                .mnc(YunXiMncEnum.match(device.getCarrier()))
                .connectiontype(YunXiConnectionTypeEnum.match(device.getConnectiontype()))
                .idfa(device.getIdfa())
                .idfv(device.getIdfv())
                .imei(device.getDid())
                .imei_md5(device.getDidmd5())
                .oaid(device.getOaid())
                .oaid_md5(device.getOaidmd5())
                .anid(device.getDpid())
                .anid_md5(device.getDpidmd5())
                .mac(StringUtils.hasText(device.getMac()) ? device.getMac() : "00:00:00:00:00")
                .city(bidRequest.getCity())
                .cip(device.getIp())
                .app_store_version(device.getAppstore_ver())
                .boot_mark(device.getBootmark())
                .update_mark(device.getUpdatemark())
                .imsi(device.getImsi())
                .brand(app.getBundle())
                .hmscore(device.getHmscore())
                .orientation(device.getOrientation().getId())
                .ssid(device.getSsid())
                .wifimac(device.getBssid())
                .romversion(device.getRomv())
                .syscomplingtime(device.getSyst())
                .build();

        if (slot.getDspSettlementType() != null && slot.getDspSettlementType() == 2) {
            yunXiReq.setPrice(imp.getBidfloor() + imp.getRofit());
        }
        Geo geo = device.getGeo();
        if (Objects.nonNull(geo)) {
            yunXiReq.setLat(Objects.nonNull(geo.getLat()) ? geo.getLat().toString() : null);
            yunXiReq.setLon(Objects.nonNull(geo.getLon()) ? geo.getLon().toString() : null);
        }

        yunXiReq.setImpid(imp.getId());
        yunXiReq.setTagid(imp.getTagid());
        yunXiReq.setBidfloor(imp.getBidfloor());
        yunXiReq.setRofit(imp.getRofit());
        return yunXiReq;
    }

    @Override
    public BidResponse getResponse(YunXiReq req, YunXiRes res, BidRequest bidRequest, Slot slot) {
        YunXiAdResBean ad = res.getAds().get(0);

        BidResponse bidResponse = BidResponse.builder()
                .tagid(req.getTagid())
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(req.getImpid())
                .slot(slot)
                //.crid()
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .basePrice(Objects.nonNull(ad.getPrice()) ? ad.getPrice() : 0)
                //.nurl(ad.get)
                .build();

        Creative creative = Creative.builder()
                .deeplink(CollectionUtils.isEmpty(ad.getDeeplink()) ? null : ad.getDeeplink().get(0))
                .clickUrl(CollectionUtils.isEmpty(ad.getLp()) ? null : ad.getLp().get(0))
                .imgUrl(ad.getImgs())
                .width(ad.getW())
                .height(ad.getH())
                .build();

        if (Objects.nonNull(ad.getNativeObj())) {
            YunXiNativeResBean nativeObj = ad.getNativeObj();
            List<YunXiImageResBean> imgs = nativeObj.getImgs();
            if (!CollectionUtils.isEmpty(imgs)) {
                YunXiImageResBean yunXiImageResBean = imgs.get(0);
                creative.setImgUrl(Collections.singletonList(yunXiImageResBean.getUrl()));
                creative.setWidth(yunXiImageResBean.getW());
                creative.setHeight(yunXiImageResBean.getH());
            }
        }


        YunXiVideoReqBean video = null;
        boolean videoNonNull = false;
        if (!CollectionUtils.isEmpty(ad.getVideo())) {
            video = ad.getVideo().get(0);
            creative.setVideoUrl(video.getUrl());
            creative.setVideoSize(Objects.nonNull(video.getLength()) ? video.getLength() * 1024L : null);
            creative.setDuration(video.getDuration());
            creative.setVideoWidth(video.getW());
            creative.setVideoHeight(video.getH());

            videoNonNull = true;
        }

        List<Track> tracking = new ArrayList<>();
        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImp(), YunXiMacroEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getHit(), YunXiMacroEnum.mappingResult()));

        if (!CollectionUtils.isEmpty(ad.getDeeplink())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDpsurl(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, ad.getDpfurl(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getSurl(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getFurl(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getBurl(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getIurl(), YunXiMacroEnum.mappingResult()));
        }

        if (videoNonNull) {
            YunXiVideoTrackResBean videoTrack = video.getTrack();
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, videoTrack.getPlay(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, videoTrack.getFinish(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, videoTrack.getClose(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, videoTrack.getSkip(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, videoTrack.getMute(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, videoTrack.getUnmute(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, videoTrack.getPause(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, videoTrack.getReplay(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, videoTrack.getFull(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNFULL, videoTrack.getUnfull(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, videoTrack.getPlay25(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, videoTrack.getPlay50(), YunXiMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, videoTrack.getPlay75(), YunXiMacroEnum.mappingResult()));
        }

        bidResponse.setCreative(creative);
        bidResponse.setTracking(tracking);
        return bidResponse;
    }
}
