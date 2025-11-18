package com.dezhong.adx.rtb.manager.tianzao;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.tianzao.enums.*;
import com.dezhong.adx.rtb.manager.tianzao.req.TianZaoReq;
import com.dezhong.adx.rtb.manager.tianzao.req.bean.TianZaoAdSlotReqBean;
import com.dezhong.adx.rtb.manager.tianzao.req.bean.TianZaoAppReqBean;
import com.dezhong.adx.rtb.manager.tianzao.req.bean.TianZaoDeviceReqBean;
import com.dezhong.adx.rtb.manager.tianzao.req.bean.TianZaoUserReqBean;
import com.dezhong.adx.rtb.manager.tianzao.res.TianZaoRes;
import com.dezhong.adx.rtb.manager.tianzao.res.bean.TianZaoAdResBean;
import com.dezhong.adx.rtb.manager.tianzao.res.bean.TianZaoTrackVoResBean;
import com.dezhong.adx.rtb.manager.tianzao.res.bean.TianZaoVideoResBean;
import io.netty.util.internal.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;

import java.math.BigDecimal;
import java.util.*;

/**
 * @author by wenfang.shen on 2022/10/9
 */
@Slf4j
@Component
public class TianZaoParamAdapter extends BasicParamAdapter<TianZaoReq, TianZaoRes> {

    public TianZaoParamAdapter() {
        mappingResult = TianZaoMacroTypeEnum.mappingResult();
    }

    @Override
    public TianZaoReq getRequest(BidRequest bidRequest, Slot slot) {
        TianZaoReq tianZaoReq = TianZaoReq.builder()
                .requestId(getBidId())
                .apiVersion("1.0")
                .sourceType(TianZaoSourceTypeEnum.APP.getValue())
                .userAgent(bidRequest.getDevice().getUa())
                .ip(bidRequest.getDevice().getIp())
                .isSupportDp(true)
                .userInfoParam(buildUserInfo(bidRequest.getUser()))
                .appInfoParam(buildAppInfo(bidRequest, slot.getDspSlotCode()))
                .deviceInfoParam(buildDeviceInfo(bidRequest.getDevice()))
                .adSlotInfoParam(buildAdSlotInfo(slot))
                .build();

        tianZaoReq.setTagid(slot.getSlotId());
        for (Imp imp : bidRequest.getImp()) {
            tianZaoReq.setImpid(imp.getId());
        }
        return tianZaoReq;
    }

    @Override
    public BidResponse getResponse(TianZaoReq req, TianZaoRes res, BidRequest bidRequest, Slot slot) {
        TianZaoAdResBean ad = res.getData().get(0).getAds().get(0);

        Creative creative = Creative.builder()
                .deeplink(ad.getDeeplink())
                .clickUrl(ad.getClickAdUrl())
                .imgUrl(ad.getImageSrcs())
                .title(ad.getTitle())
                .textDesc(ad.getDescriptions())
                .logoUrl(ad.getIconSrcs())
                .appPkg(ad.getPackageName())
                .appName(ad.getAppName())
                .build();

        TianZaoVideoResBean video = ad.getVideo();
        if (Objects.nonNull(video)) {
            creative.setVideoUrl(video.getVideoUrl())
                    .setVideoSize((long) video.getSize())
                    .setDuration(video.getVideoDuration())
                    .setVideoWidth(video.getVideoWidth())
                    .setVideoHeight(video.getVideoHeight());
        }

        List<Track> tracking = new ArrayList<>();
        Map<Integer, List<String>> tracksMap = new HashMap<>();
        List<TianZaoTrackVoResBean> tracks = ad.getTracks();
        tracks.forEach(item -> tracksMap.put(item.getType(), item.getUrls()));

        tracking.add(macroSubstitution(EventTypeEnum.IMP, tracksMap.get(TianZaoTrackTypeEnum.IMP.getType()),TianZaoMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, tracksMap.get(TianZaoTrackTypeEnum.CLICK.getType()),TianZaoMacroTypeEnum.mappingResult()));

        if (!StringUtil.isNullOrEmpty(ad.getDownloadUrl())){
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, tracksMap.get(TianZaoTrackTypeEnum.DOWN_START.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, tracksMap.get(TianZaoTrackTypeEnum.DOWN_END.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START,tracksMap.get(TianZaoTrackTypeEnum.INSTALL_START.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END,tracksMap.get(TianZaoTrackTypeEnum.INSTALL_END.getType()),TianZaoMacroTypeEnum.mappingResult()));
        }

        if(!StringUtil.isNullOrEmpty(ad.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, tracksMap.get(TianZaoTrackTypeEnum.DP_SUCC.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, tracksMap.get(TianZaoTrackTypeEnum.DP_FAIL.getType()),TianZaoMacroTypeEnum.mappingResult()));
        }

        if (Objects.nonNull(video) && !StringUtil.isNullOrEmpty(ad.getVideo().getVideoUrl())) {
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_START.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_ONE_QUARTER.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_HALF.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_THREE_QUARTER.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_END.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_SKIP.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_FULL.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNFULL, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_UNFULL.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_SUCCESS, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_LOAD_SUCCESS.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_FAIL, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_LOAD_FAIL.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_MUTE.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_UNMUTE.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_PAUSE.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_REPLAY.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_CLOSE.getType()),TianZaoMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLICK, tracksMap.get(TianZaoTrackTypeEnum.VIDEO_CLICK.getType()),TianZaoMacroTypeEnum.mappingResult()));
        }

        return BidResponse.builder()
                .tagid(req.getTagid())
                .slot(slot)
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(req.getImpid())
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .creative(creative)
                .tracking(tracking)
                .build();
    }

    private TianZaoAdSlotReqBean buildAdSlotInfo(Slot slot) {
        String dspSlotExt = slot.getDspSlotExt();
        if (StringUtil.isNullOrEmpty(dspSlotExt)) {
            log.error("甜数据获取dspSlotExt异常，dspSlotExt 为空");
        }
        TianZaoConfig tianZaoConfig = JSON.parseObject(dspSlotExt, TianZaoConfig.class);
        Integer adType = TianZaoAdTypeEnum.match(slot.getSlotTypeId());
        return TianZaoAdSlotReqBean.builder()
                .adType(adType)
                .position(TianZaoPositionEnum.match(adType))
                .width(tianZaoConfig.getWidth())
                .height(tianZaoConfig.getHeight())
                .build();
    }

    private TianZaoDeviceReqBean buildDeviceInfo(Device device) {
        return TianZaoDeviceReqBean.builder()
                .deviceId(getRequestId(device.getOs(), device))
                .imei(device.getDid())
                .imeiMd5(device.getDidmd5())
                .oaid(device.getOaid())
                .openUdid(device.getOpenudid())
                .ssid(device.getSsid())
                .wifiMac(device.getBssid())
                .mac(device.getMac())
                .imsi(device.getImsi())
                .deviceType(device.getDevicetype().getIndex())
                .os(TianZaoOsEnum.find(device.getOs()))
                .osVersion(device.getOsv())
                .vendor(device.getMake())
                .model(device.getModel())
                .language("中文")
                .connType(TianZaoConnTypeEnum.find(device.getConnectiontype()))
                .operatorType(TianZaoOperatorTypeEnum.find(device.getCarrier()))
                .screenWidth(device.getW())
                .screenHeight(device.getH())
                .orientation(device.getOrientation().getId())
                .dpi(Objects.isNull(device.getDip())?null:device.getDip().floatValue())
                .romVersion(device.getRomv())
                .sysComplingTime(device.getSyst())
                .diskSize(byteToGB(device.getDisk_total()))
                .memorySize(byteToGB(device.getMem_total()))
                .cpuNumber(device.getCpu_num())
                .lmt(ifSetLmt(device.getOs(), device.getIdfa()) ? TianZaolmtEnum.AUTHORIZATION.getIndex() : 0)
                .caid(device.getCaid())
                .bootMark(device.getBootmark())
                .updateMark(device.getUpdatemark())
                .appStoreVersion(device.getAppstore_ver())
                .hmsVersion(device.getHmscore())
                .ppi(device.getPpi())
                .idfv(device.getIdfv())
                .idfvMd5(StringUtil.isNullOrEmpty(device.getIdfv()) ? null : idfvToMd5(device.getIdfv()))
                .mcc("460")
                .build();
    }

    private TianZaoAppReqBean buildAppInfo(BidRequest bidRequest, String appId) {
        Geo geo = bidRequest.getDevice().getGeo();
        App app = bidRequest.getApp();
        return TianZaoAppReqBean.builder()
                .appId(appId)
                .appName(app.getName())
                .packageName(app.getBundle())
                .version(app.getVer())
                .latitude(setLat(geo))
                .longitude(setLng(geo))
                .storeUrl(app.getStoreurl())
                .build();
    }

    private TianZaoUserReqBean buildUserInfo(User user) {
        if (Objects.nonNull(user)){
            TianZaoUserReqBean userInfo = new TianZaoUserReqBean();
            userInfo.setGender(TainZaoGenderEnum.match(user.getGender()));
            userInfo.setKeywords(user.getKeywords());
            return userInfo;
        }
        return null;
    }

    private String idfvToMd5(String idfv) {
        return DigestUtils.md5DigestAsHex(idfv.getBytes());
    }

    private boolean ifSetLmt(OsTypeEnum osType, String idfa) {
        return osType == OsTypeEnum.IOS && !StringUtil.isNullOrEmpty(idfa);
    }

    private String getRequestId(OsTypeEnum osTypeEnum, Device device) {
        if (osTypeEnum == OsTypeEnum.ANDROID) {
            return device.getDpid();
        } else if (osTypeEnum == OsTypeEnum.IOS) {
            return device.getIdfa();
        } else {
            return null;
        }
    }

    private int byteToGB(Long diskTotal) {
        int diskSizeInt = 0;
        if (Objects.isNull(diskTotal) || diskTotal == 0L) {
            return diskSizeInt;
        }
        // BM*M*G = 1073741824
        BigDecimal rate = new BigDecimal("1073741824");
        BigDecimal bigDecimal = new BigDecimal(diskTotal.doubleValue());
        BigDecimal diskSize = bigDecimal.divideToIntegralValue(rate);
        return diskSize.intValue();
    }

    private String setLat(Geo geo) {
        if (Objects.nonNull(geo) && Objects.nonNull(geo.getLat())) {
            return String.valueOf(geo.getLat());
        }
        return "0.00";
    }

    private String setLng(Geo geo) {
        if (Objects.nonNull(geo) && Objects.nonNull(geo.getLon())) {
            return String.valueOf(geo.getLon());
        }
        return "0.00";
    }
}
