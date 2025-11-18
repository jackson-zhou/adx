package com.dezhong.adx.rtb.manager.yiguang;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.yiguang.enums.*;
import com.dezhong.adx.rtb.manager.yiguang.req.YiGuangReq;
import com.dezhong.adx.rtb.manager.yiguang.req.bean.YiGuangDeviceReq;
import com.dezhong.adx.rtb.manager.yiguang.req.bean.YiGuangExtReq;
import com.dezhong.adx.rtb.manager.yiguang.res.YiGuangRes;
import com.dezhong.adx.rtb.manager.yiguang.res.bean.YiGuangExtRes;
import com.dezhong.adx.rtb.manager.yiguang.res.bean.YiGuangImpRes;
import com.dezhong.adx.rtb.manager.yiguang.res.bean.YiGuangVideoRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author by szl on 2023/10/10 18:03.
 */
@Component
public class YiGuangParamAdapter extends BasicParamAdapter<YiGuangReq, YiGuangRes> {
    public YiGuangParamAdapter() {
        mappingResult = YiGuangMacroTypeEnum.mappingResult();
    }

    @Override
    public YiGuangReq getRequest(BidRequest bidRequest, Slot slot) {
        if (ObjectUtil.isEmpty(bidRequest.getApp()) || ObjectUtil.isEmpty(bidRequest.getDevice()) || ObjectUtil.isEmpty(slot)) {
            return null;
        }
        App app = bidRequest.getApp();
        Device device = bidRequest.getDevice();

        YiGuangConfig yiGuangConfig = JSON.parseObject(slot.getDspSlotExt(), YiGuangConfig.class);
        String time = String.valueOf(System.currentTimeMillis());
        String toKen = yiGuangConfig.getAppId() + yiGuangConfig.getAppKey() + time;
        YiGuangReq yiGuangReq = YiGuangReq.builder()
                .version("2.1.0")
                .time(time)
                .token(DigestUtils.md5DigestAsHex(toKen.getBytes(StandardCharsets.UTF_8)))
                .reqid(getBidId())
                .protocol_type(1)
                .appid(yiGuangConfig.getAppId())
                .appname(app.getName())
                .appver(app.getVer())
                .deeplink_mode(1)
                .bundle(app.getBundle())
                .adspotid(slot.getDspSlotCode())
                .ip(device.getIp())
                .ua(device.getUa())
                .make(device.getMake())
                .model(device.getModel())
                .brand(device.getMake())
                .os(YiGuangOsTypeEnum.match(device.getOs()))
                .osv(device.getOsv())
                .carrier(YiGuangCarrierTypeReqEnum.match(device.getCarrier()))
                .network(YiguangConnectionTypeReqEnum.match(device.getConnectiontype()))
                .sw(device.getW())
                .sh(device.getH())
                .ppi(device.getPpi())
                .dpi(ObjectUtil.isNotEmpty(device.getDip()) ? device.getDip().intValue() : null)
                .density(ObjectUtil.isNotEmpty(device.getDip()) ? device.getDip().floatValue() : null)
                .oaid(device.getOaid())
                .imei(device.getDid())
                .imei_md5(device.getIdfamd5())
                .mac(device.getMac())
                .androidid(device.getDpid())
                .androidid_md5(device.getDpidmd5())
                .imsi(device.getImsi())
                .idfa(device.getIdfa())
                .idfa_md5(device.getIdfamd5())
                .idfv(device.getIdfv())
                .orientation(YiGuangOrientationEnum.match(device.getOrientation()))
                .impsize(1)
                .lat(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                .lon(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                .devicetype(YiGuangDeviceTypeEnum.match(device.getDevicetype()))
                .app_store_ver(device.getAppstore_ver())
                .device(setDevice(device))
                .ext(setExt(device))
                .build();

        for (Imp imp : bidRequest.getImp()) {
            yiGuangReq.setBidPrice((long) (imp.getBidfloor() + imp.getRofit()));

            yiGuangReq.setBidfloor(imp.getBidfloor());
            yiGuangReq.setRofit(imp.getRofit());
            yiGuangReq.setImpid(imp.getId());
            yiGuangReq.setTagid(imp.getTagid());

            return yiGuangReq;
        }
        return null;
    }

    /**
     * 手动设置 device 实体
     *
     * @param device Device
     * @return YiGuangDeviceReq
     */
    private YiGuangDeviceReq setDevice(Device device) {
        return YiGuangDeviceReq.builder()
                .boot_mark(device.getBootmark())
                .update_mark(device.getUpdatemark())
                .caid(device.getCaid())
                .caidVersion(device.getCaid_version())
                .aaid(device.getAaid())
                .paid(device.getPaid())
                .init_time(device.getSystem_init_time())
                .upgrade_time(device.getSystem_update_sec())
                .boot_time(device.getDevice_start_sec())
                .mem_capacity(device.getMem_total())
                .disk_capacity(device.getDisk_total())
                .cpu_num(device.getCpu_num())
                .build();
    }

    /**
     * 手动设置 ext 实体
     *
     * @param device Device
     * @return YiGuangExtReq
     */
    private YiGuangExtReq setExt(Device device) {
        return YiGuangExtReq.builder()
                .verCodeOfHms(device.getHmscore())
                .build();
    }

    @Override
    public BidResponse getResponse(YiGuangReq req, YiGuangRes res, BidRequest bidRequest, Slot slot) {
        YiGuangImpRes ad = res.getImp().get(0);
        slot.setEkey(ad.getWinPriceKey());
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
                .nurls(ad.getNurls())
                .build();

        Creative creative = Creative.builder()
                .title(ad.getTitle())
                .textDesc(ad.getDesc())
                .clickUrl(ad.getLink())
                .deeplink(OsTypeEnum.IOS.equals(bidRequest.getDevice().getOs()) ? StringUtils.hasText(ad.getUniversalLink()) ? ad.getUniversalLink() : ad.getDeeplink() : ad.getDeeplink())
                .width(ObjectUtil.isNotEmpty(ad.getWidth()) ? ad.getWidth().intValue() : null)
                .height(ObjectUtil.isNotEmpty(ad.getHeight()) ? ad.getHeight().intValue() : null)
                .build();

        if (ObjectUtil.isNotEmpty(ad.getDownloadApp())) {
            creative.setAppPkg(ad.getDownloadApp().getPackageName());
            creative.setAppName(ad.getDownloadApp().getName());
        }

        if (ObjectUtil.isNotEmpty(ad.getExt())) {
            YiGuangExtRes extRes = ad.getExt();
            creative.setMini_program_id(extRes.getUserName());
            creative.setMini_program_path(extRes.getPath());
        }

        if (CollectionUtil.isNotEmpty(ad.getImages())) {
            ad.getImages().forEach(info -> {
                imgs.add(info.getUrl());
                creative.setHeight(info.getHeight());
                creative.setWidth(info.getWidth());
            });
        }

        if (CollectionUtil.isNotEmpty(ad.getVideos())) {
            YiGuangVideoRes videoRes = ad.getVideos().get(0);
            creative.setVideoUrl(videoRes.getUrl());
            creative.setDuration(videoRes.getDuration());

            if (ObjectUtil.isNotEmpty(videoRes.getCover())) {
                imgs.add(videoRes.getCover().getUrl());
            }

            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, ad.getStarttk(), YiGuangMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, ad.getFirsttk(), YiGuangMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, ad.getMidtk(), YiGuangMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, ad.getThirdtk(), YiGuangMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, ad.getEndtk(), YiGuangMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, ad.getClosetk(), YiGuangMacroTypeEnum.mappingResult()));
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImptk(), YiGuangMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClicktk(), YiGuangMacroTypeEnum.mappingResult()));
        if (StringUtils.hasText(creative.getDeeplink())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDeeplinktk(), YiGuangMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, ad.getDeeplinkfailtk(), YiGuangMacroTypeEnum.mappingResult()));
        }
        if (StringUtils.hasText(creative.getAppPkg())) {
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getDownloadtk(), YiGuangMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getDownloadedtk(), YiGuangMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getInstalltk(), YiGuangMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getInstalledtk(), YiGuangMacroTypeEnum.mappingResult()));
        }
        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
