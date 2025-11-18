package com.dezhong.adx.rtb.manager.maihan;

import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.App;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Creative;
import com.dezhong.adx.rtb.bean.bid.Device;
import com.dezhong.adx.rtb.bean.bid.Geo;
import com.dezhong.adx.rtb.bean.bid.Imp;
import com.dezhong.adx.rtb.bean.bid.Track;
import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.maihan.enums.MaiHanConnectionTypeEnum;
import com.dezhong.adx.rtb.manager.maihan.enums.MaiHanOrientationEnum;
import com.dezhong.adx.rtb.manager.maihan.req.bean.MaiHanDeviceReqBean;
import com.dezhong.adx.rtb.manager.maihan.req.bean.MaiHanNetworkReqBean;
import com.dezhong.adx.rtb.manager.maihan.req.bean.MaiHanPosReqBean;
import com.dezhong.adx.rtb.manager.maihan.resp.MaiHanRes;
import com.dezhong.adx.rtb.manager.maihan.resp.bean.MaiHanPosResBean;
import com.dezhong.adx.rtb.manager.maihan.resp.bean.MaiHanVideoResBean;
import com.dezhong.adx.rtb.manager.maihan.enums.MaiHanCarrierEnum;
import com.dezhong.adx.rtb.manager.maihan.enums.MaiHanMacroTypeEnum;
import com.dezhong.adx.rtb.manager.maihan.enums.MaiHanOsTypeEnum;
import com.dezhong.adx.rtb.manager.maihan.req.MaiHanReq;
import com.dezhong.adx.rtb.manager.maihan.req.bean.MaiHanGeoReqBean;
import com.dezhong.adx.rtb.manager.maihan.req.bean.MaiHanMediaReqBean;
import com.dezhong.adx.rtb.manager.maihan.resp.bean.MaiHanAdtrackingResBean;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author by wenfang.shen on 2022/10/25
 */
@Slf4j
@Component
public class MaiHanParamAdapter extends BasicParamAdapter<MaiHanReq, MaiHanRes> {

    public MaiHanParamAdapter() {
        mappingResult = MaiHanMacroTypeEnum.mappingResult();
    }

    private Integer getDevicetype(DeviceTypeEnum deviceTypeEnum) {
        Integer deviceTypeEnumIndex = deviceTypeEnum.getIndex();
        if (deviceTypeEnumIndex > 2) {
            return DeviceTypeEnum.UNKNOWN.getIndex();
        }
        return deviceTypeEnumIndex;
    }

    private MaiHanDeviceReqBean buildDevice(Device device) {
        return MaiHanDeviceReqBean.builder()
                .idfa(device.getIdfa())
                .openudid(device.getOpenudid())
                .imei(device.getDid())
                .android_id(device.getDpid())
                .mac(device.getMac())
                .oaid(device.getOaid())
                .oaid_md5(device.getOaidmd5())
                //.android_ad_id()
                .idfa_md5(device.getIdfamd5())
                .imei_md5(device.getDidmd5())
                .androidid_md5(device.getDpidmd5())
                .model(device.getModel())
                .manufacturer(device.getMake())
                .device_type(getDevicetype(device.getDevicetype()))
                .os(MaiHanOsTypeEnum.match(device.getOs()))
                .os_version(device.getOsv())
                .screen_width(device.getW())
                .screen_height(device.getH())
                .orientation(MaiHanOrientationEnum.match(device.getOrientation()))
                .ua(device.getUa())
                .dpi(Objects.nonNull(device.getDip()) ? device.getDip().intValue() : null)
                .imsi(device.getImsi())
                .hms_ver_code(device.getHmscore())
                .boot_mark(device.getBootmark())
                .update_mark(device.getUpdatemark())
                .build();
    }

    private MaiHanNetworkReqBean buildNetwork(Device device) {
        return MaiHanNetworkReqBean.builder()
                .connect_type(MaiHanConnectionTypeEnum.match(device.getConnectiontype()))
                .carrier(MaiHanCarrierEnum.match(device.getCarrier()))
                .build();
    }

    @Override
    public MaiHanReq getRequest(BidRequest bidRequest, Slot slot) {
        Imp imp = bidRequest.getImp().get(0);

        Device device = bidRequest.getDevice();
        App app = bidRequest.getApp();

        // 构建Media
        MaiHanMediaReqBean maiHanMediaReqBean = MaiHanMediaReqBean.builder()
                .app_id(slot.getDspSlotExt())
                .app_bundle_id(app.getBundle())
                .app_version(app.getVer())
                .am_ver_code(device.getAppstore_ver())
                .build();

        MaiHanReq maiHanReq = MaiHanReq.builder()
                .api_version("2.5.8")
                .pos(MaiHanPosReqBean.builder().id(slot.getDspSlotCode()).bid_type(1).bid_floor(imp.getBidfloor() + imp.getRofit()).build())
                .media(maiHanMediaReqBean)
                .device(buildDevice(device))
                .network(buildNetwork(device))
                .build();

        Geo geo = device.getGeo();
        if (Objects.nonNull(geo)){
            MaiHanGeoReqBean maiHanGeoReqBean = MaiHanGeoReqBean.builder()
                    .lat(Objects.nonNull(geo.getLat())?geo.getLat().intValue():null)
                    .lng(Objects.nonNull(geo.getLon())?geo.getLon().intValue():null)
                    .build();
            maiHanReq.setGeo(maiHanGeoReqBean);
        }

        maiHanReq.setImpid(imp.getId());
        maiHanReq.setTagid(imp.getTagid());
        maiHanReq.setBidfloor(imp.getBidfloor());
        maiHanReq.setRofit(imp.getRofit());
        return maiHanReq;
    }

    @Override
    public BidResponse getResponse(MaiHanReq req, MaiHanRes res, BidRequest bidRequest, Slot slot) {
        List<Track> tracking = new ArrayList<>();
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .impid(req.getImpid())
                .tagid(slot.getSlotId())
                .slot(slot)
                .build();

        // 本次请求的广告位id
        String id = req.getPos().getId();

        Map<String, List<MaiHanPosResBean>> dataMap = res.getData();
        List<MaiHanPosResBean> posResList = dataMap.get(id);
        MaiHanPosResBean posRes = posResList.get(0);

        if (posRes.getBid_price() > 0){
            bidResponse.setBasePrice(posRes.getBid_price());
        }

        // 设置素材信息
        Creative creative = Creative.builder()
                .deeplink(posRes.getDeeplink_url())
                .clickUrl(posRes.getClick_link())
                .imgUrl(posRes.getImg_url())
                .videoUrl(posRes.getVideo_url())
                .duration(posRes.getVideo_duration())
                .width(posRes.getImg_w())
                .height(posRes.getImg_h())
                .title(posRes.getTitle())
                .textDesc(CollectionUtils.isEmpty(posRes.getDescription()) ? null : posRes.getDescription().get(0))
                .logoUrl(posRes.getMob_adlog())
                .appPkg(posRes.getApp_package())
                .build();

        // 上报-展示｜点击
        tracking.add(macroSubstitution(EventTypeEnum.IMP, posRes.getImpression_link(), MaiHanMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, posRes.getClick_link2(), MaiHanMacroTypeEnum.mappingResult()));

        Map<Integer, List<String>> adTrackMap = new HashMap<>();
        List<MaiHanAdtrackingResBean> adTracking = posRes.getAd_tracking();
        if (!CollectionUtils.isEmpty(adTracking)) {
            adTrackMap = adTracking.stream().collect(Collectors.toMap(MaiHanAdtrackingResBean::getTracking_event, MaiHanAdtrackingResBean::getTracking_url));
        }

        // 上报-DP
        if (StringUtils.hasText(posRes.getDeeplink_url())) {
            //102003:APP下载开始、102000:APP下载完成、102004:APP安装开始、102001:APP安装完成
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, adTrackMap.get(104001), MaiHanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, adTrackMap.get(102003), MaiHanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, adTrackMap.get(102000), MaiHanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, adTrackMap.get(102004), MaiHanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, adTrackMap.get(102001), MaiHanMacroTypeEnum.mappingResult()));
        }

        MaiHanVideoResBean video = posRes.getVideo();
        if (Objects.nonNull(video)) {
            creative.setVideoUrl(video.getV_url());
            creative.setVideoWidth(posRes.getImg_w());
            creative.setVideoHeight(posRes.getImg_h());

            // 上报-视频
            //101000:视频广告开始播放 101001:视频广告全屏播放 101002:视频广告结束 101003:点击预览图播放视频
            //101014:视频广告播放1/4进度上报 101012:视频广告播放1/2进度上报 101034:视频广告播放3/4进度上报
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, adTrackMap.get(101000), MaiHanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, adTrackMap.get(101002), MaiHanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLICK, adTrackMap.get(101003), MaiHanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, adTrackMap.get(101001), MaiHanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, adTrackMap.get(101014), MaiHanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, adTrackMap.get(101012), MaiHanMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, adTrackMap.get(101034), MaiHanMacroTypeEnum.mappingResult()));
        }

        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

}



