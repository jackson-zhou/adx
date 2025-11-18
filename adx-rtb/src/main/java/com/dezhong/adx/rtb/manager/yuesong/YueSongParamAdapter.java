package com.dezhong.adx.rtb.manager.yuesong;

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
import com.dezhong.adx.rtb.manager.yuesong.enums.YueSongAdtEnum;
import com.dezhong.adx.rtb.manager.yuesong.enums.YueSongConnectTypeEnum;
import com.dezhong.adx.rtb.manager.yuesong.enums.YueSongMacroTypeEnum;
import com.dezhong.adx.rtb.manager.yuesong.enums.YueSongOsEnum;
import com.dezhong.adx.rtb.manager.yuesong.req.YueSongReq;
import com.dezhong.adx.rtb.manager.yuesong.req.bean.YueSongDeviceReqBean;
import com.dezhong.adx.rtb.manager.yuesong.req.bean.YueSongMediaReqBean;
import com.dezhong.adx.rtb.manager.yuesong.req.bean.YueSongNetworkReqBean;
import com.dezhong.adx.rtb.manager.yuesong.res.YueSongRes;
import com.dezhong.adx.rtb.manager.yuesong.res.bean.YueSongAdResBean;
import com.dezhong.adx.rtb.manager.yuesong.res.bean.YueSongVideoResBean;
import com.dezhong.adx.rtb.manager.yuesong.res.bean.YueSongVideoTrackingResBean;
import com.dezhong.adx.rtb.util.MoneyUtils;
import com.dezhong.adx.rtb.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author by wenfang.shen on 2022/10/19
 */
@Slf4j
@Component
public class YueSongParamAdapter extends BasicParamAdapter<YueSongReq, YueSongRes> {

    public YueSongParamAdapter() {
        mappingResult = YueSongMacroTypeEnum.mappingResult();
    }


    @Override
    public YueSongReq getRequest(BidRequest bidRequest, Slot slot) {
        Imp imp = bidRequest.getImp().get(0);
        Device device = bidRequest.getDevice();

        YueSongReq yueSongReq = YueSongReq.builder()
                .reqid(getBidId())
                .cootype("2")
                .floor(MoneyUtils.sysUnitToYuan(imp.getBidfloor()+imp.getRofit()).floatValue())
                .media(buildMedia(imp,bidRequest.getApp(),slot))
                .device(buildDevice(device))
                .network(buildNetwork(device))
                .build();

        yueSongReq.setImpid(imp.getId());
        yueSongReq.setTagid(imp.getTagid());
        yueSongReq.setBidfloor(imp.getBidfloor());
        yueSongReq.setRofit(imp.getRofit());
        return yueSongReq;
    }

    @Override
    public BidResponse getResponse(YueSongReq req, YueSongRes res, BidRequest bidRequest, Slot slot) {
        YueSongAdResBean ad = res.getAds().get(0);
        BidResponse bidResponse = BidResponse.builder()
                .tagid(req.getTagid())
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(req.getImpid())
                .slot(slot)
                //.crid()
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .basePrice(Objects.nonNull(ad.getPrice())?MoneyUtils.yuanTosysUnit(new BigDecimal(ad.getPrice())):0)
                .nurl(ad.getWurl())
                .build();

        Creative creative = Creative.builder()
                .deeplink(ad.getDplink())
                .clickUrl(ad.getUrl())
                .imgUrl(ad.getImgs())
                .width(StringUtil.isEmpty(ad.getW())?null:Integer.parseInt(ad.getW()))
                .height(StringUtil.isEmpty(ad.getH())?null:Integer.parseInt(ad.getH()))
                .title(ad.getTitle())
                .textDesc(ad.getText())
                .appPkg(ad.getPack())
                .appName(ad.getAppname())
                .build();

        List<Track> tracking = new ArrayList<>();
        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImptks(), YueSongMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClktks(), YueSongMacroTypeEnum.mappingResult()));

        if (!StringUtil.isEmpty(ad.getDplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDptks(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getSdwntks(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getEdwntks(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getSistks(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getEistks(), YueSongMacroTypeEnum.mappingResult()));
        }

        YueSongVideoResBean video = ad.getVideo();
        if (Objects.nonNull(video)) {

            creative.setVideoUrl(video.getVurl())
                    .setDuration(video.getVtime())
                    .setVideoWidth(StringUtil.isEmpty(ad.getW()) ? null : Integer.parseInt(ad.getW()))
                    .setVideoHeight(StringUtil.isEmpty(ad.getH()) ? null : Integer.parseInt(ad.getH()))
                    .setAppPkg(video.getPack())
                    .setAppName(video.getAppname())
                    .setAppIconUrl(video.getAppIcon())
            ;
            YueSongVideoTrackingResBean videoTracking = video.getVideoTracking();
            //tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_SUCCESS, , YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, videoTracking.getStart(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, videoTracking.getEnd(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLICK, videoTracking.getCardClick(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, videoTracking.getClose(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, videoTracking.getSkip(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, videoTracking.getMute(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, videoTracking.getCancelMute(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, videoTracking.getSuspend(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, videoTracking.getCancelSuspend(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, videoTracking.getFull(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, videoTracking.getFirstQuartile(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, videoTracking.getMidPoint(), YueSongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, videoTracking.getThirdQuartile(), YueSongMacroTypeEnum.mappingResult()));
        }

        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);

        return bidResponse;
    }

    private YueSongMediaReqBean buildMedia(Imp imp, App app, Slot slot) {
        return YueSongMediaReqBean.builder()
                .pid(slot.getDspSlotExt())
                .adid(slot.getDspSlotCode())
                .adt(YueSongAdtEnum.match(slot.getSlotTypeId()))
                .width(imp.getW())
                .height(imp.getH())
                .bundle(app.getBundle())
                .appname(app.getName())
                .appver(app.getVer())
                .dpt(1)
                .ottime(400)
                .build();
    }

    private YueSongDeviceReqBean buildDevice(Device device) {
        YueSongDeviceReqBean yueSongDeviceReqBean = YueSongDeviceReqBean.builder()
                .imei(device.getDid())
                .idfa(device.getIdfa())
                .caid(device.getCaid())
                .aid(device.getDpid())
                .oaid(device.getOaid())
                .imsi(StringUtil.isEmpty(device.getImsi())?"46000":device.getImsi())
                .mac(StringUtil.isEmpty(device.getMac())?"02:00:00:00:00:00":device.getMac())
                .model(device.getModel())
                .brand(device.getMake())
                .vendor(device.getMake())
                .os(YueSongOsEnum.match(device.getOs()))
                .osver(device.getOsv())
                .sw(device.getW())
                .sh(device.getH())
                .ua(device.getUa())
                .scmd(Objects.isNull(device.getDip()) ? null : device.getDip().toString())
                .boot_mark(device.getBootmark())
                .update_mark(device.getUpdatemark())
                .appstore_ver(device.getAppstore_ver())
                .hmscore(device.getHmscore())
                .build();
        Geo geo = device.getGeo();
        yueSongDeviceReqBean.setLat(Objects.nonNull(geo.getLat()) ? geo.getLat().toString() : null);
        yueSongDeviceReqBean.setLon(Objects.nonNull(geo.getLon()) ? geo.getLon().toString() : null);
        if (Objects.nonNull(device.getW()) && Objects.nonNull(device.getH())) {
            yueSongDeviceReqBean.setDpi(device.getW() * device.getH());
        }
        return yueSongDeviceReqBean;
    }

    private YueSongNetworkReqBean buildNetwork(Device device) {
        return YueSongNetworkReqBean.builder()
                .connect_type(YueSongConnectTypeEnum.match(device.getConnectiontype()))
                .ip(device.getIp())
                .build();
    }
}
