package com.dezhong.adx.rtb.manager.yongqi;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.yongqi.enums.*;
import com.dezhong.adx.rtb.manager.yongqi.req.YongQiReq;
import com.dezhong.adx.rtb.manager.yongqi.req.bean.YongQiDeviceReq;
import com.dezhong.adx.rtb.manager.yongqi.req.bean.YongQiExtReq;
import com.dezhong.adx.rtb.manager.yongqi.res.YongQiRes;
import com.dezhong.adx.rtb.manager.yongqi.res.bean.YongQiImpRes;
import com.dezhong.adx.rtb.manager.yongqi.res.bean.YongQiVideoRes;
import com.dezhong.adx.rtb.util.AesUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * @author by szl on 2024/3/5 11:39.
 */
@Component
public class YongQiParamAdapter extends BasicParamAdapter<YongQiReq, YongQiRes> {
    public YongQiParamAdapter() {
        mappingResult = YongQiMacroTypeEnum.mappingResult();
    }

    @Override
    public YongQiReq getRequest(BidRequest bidRequest, Slot slot) {
        if (!StringUtils.hasText(slot.getDspSlotExt()) || ObjectUtil.isEmpty(bidRequest.getApp()) || ObjectUtil.isEmpty(bidRequest.getDevice())) {
            return null;
        }
        App app = bidRequest.getApp();
        Device device = bidRequest.getDevice();
        YongQiConfig config = JSON.parseObject(slot.getDspSlotExt(), YongQiConfig.class);
        String time = String.valueOf(System.currentTimeMillis());
        String toKen = config.getAppid() + config.getAppkey() + time;
        YongQiReq yongQiReq = YongQiReq.builder()
                .version("2.0")
                .time(time)
                .token(DigestUtils.md5DigestAsHex(toKen.getBytes(StandardCharsets.UTF_8)).toLowerCase(Locale.ROOT))
                .reqid(getBidId())
                .protocol_type(1)
                .appid(config.getAppid())
                .appname(app.getName())
                .appver(app.getVer())
                .deeplink_mode(1)
                .bundle(app.getBundle())
                .adspotid(slot.getDspSlotCode())
                .ip(device.getIp())
                .ua(device.getUa())
                .make(device.getMake())
                .model(device.getModel())
                .brand(device.getModel())
                .carrier(device.getCarrier().getIndex().toString())
                .os(YongQiOsTypeEnum.match(device.getOs()))
                .osv(device.getOsv())
                .network(YongQiConnectionTypeReqEnum.match(device.getConnectiontype()))
                .sw(device.getW())
                .sh(device.getH())
                .ppi(device.getPpi())
                .dpi(device.getPpi())
                .density(ObjectUtil.isNotEmpty(device.getDip()) ? device.getDip().floatValue() : null)
                .oaid(device.getOaid())
                .imei(device.getDid())
                .imei_md5(device.getDidmd5())
                .mac(device.getMac())
                .androidid(device.getDpid())
                .androidid_md5(device.getDpidmd5())
                .imsi(device.getImsi())
                .idfa(device.getIdfa())
                .idfa_md5(device.getIdfamd5())
                .orientation(YongQiOrientationEnum.match(device.getOrientation()))
                .impsize(1)
                .lat(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                .lon(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                .devicetype(YongQiDeviceTypeEnum.match(device.getDevicetype()))
                .app_store_ver(device.getAppstore_ver())
                .device(setDevice(bidRequest.getDevice()))
                .ext(setExt(bidRequest.getDevice()))
                .build();

        for (Imp imp : bidRequest.getImp()) {
            if (imp.getBidfloor() > 0) {
                yongQiReq.setBidPrice(imp.getBidfloor() + imp.getRofit());
            }

            yongQiReq.setBidfloor(imp.getBidfloor());
            yongQiReq.setRofit(imp.getRofit());
            yongQiReq.setImpid(imp.getId());
            yongQiReq.setTagid(imp.getTagid());
            return yongQiReq;
        }
        return null;
    }

    /**
     * 手动设置 ext 实体
     *
     * @param device Device
     * @return YongQiExtReq
     */
    private YongQiExtReq setExt(Device device) {
        return YongQiExtReq.builder()
                .verCodeOfHms(device.getHmscore())
                .build();
    }

    /**
     * 手动设置 device 实体
     *
     * @param device Device
     * @return YongQiDeviceReq
     */
    private YongQiDeviceReq setDevice(Device device) {
        return YongQiDeviceReq.builder()
                .boot_mark(device.getBootmark())
                .update_mark(device.getUpdatemark())
                .caid(device.getCaid())
                .caidVersion(device.getCaid_version())
                .build();
    }

    @Override
    public BidResponse getResponse(YongQiReq req, YongQiRes res, BidRequest bidRequest, Slot slot) {
        YongQiImpRes ad = res.getImp().get(0);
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
                .nurls(ad.getNurls())
                .build();

        if (ObjectUtil.isNotEmpty(ad.getPriceUnit()) && ad.getPriceUnit().equals(1)) {
            //如果单位是 元 则成以 100 等于分计算
            ad.setPrice(ad.getPrice() * 100);
        }

        if (ObjectUtil.isNotEmpty(ad.getWinPriceIsEnc()) && ad.getWinPriceIsEnc().equals(1)) {
            slot.setEkey(ad.getWinPriceKey() + "_" + ad.getPriceUnit());
        }

        bidResponse.setBasePrice(ObjectUtil.isNotEmpty(ad.getPrice()) ? ad.getPrice().intValue() : 0);

        Creative creative = Creative.builder()
                .title(ad.getTitle())
                .textDesc(ad.getDesc())
                .clickUrl(ad.getLink())
                .deeplink(StringUtils.hasText(ad.getDeeplink()) ? ad.getDeeplink() : ad.getUniversalLink())
                .build();

        if (ObjectUtil.isNotEmpty(ad.getDownloadtk())){
            creative.setAppName(ad.getDownloadApp().getName());
            creative.setAppPkg(ad.getDownloadApp().getPackageName());
            creative.setDeveloperName(ad.getDownloadApp().getDeveloper());
            creative.setVer(ad.getDownloadApp().getVersion());
            creative.setPrivacyUrl(ad.getDownloadApp().getPrivacyUrl());
            creative.setPermission_url(ad.getDownloadApp().getPermissionUrl());
            creative.setIntroUrl(ad.getDownloadApp().getIntro());
        }
        if (ObjectUtil.isNotEmpty(ad.getExt())){
            creative.setMini_program_id(ad.getExt().getUserName());
            creative.setMini_program_path(ad.getExt().getPath());
        }

        if (CollectionUtil.isNotEmpty(ad.getImages())) {
            ad.getImages().forEach(img -> {
                imgs.add(img.getUrl());
                creative.setHeight(img.getHeight());
                creative.setWidth(img.getWidth());
            });
        }
        if (ObjectUtil.isNotEmpty(ad.getVideos())) {
            YongQiVideoRes videoRes = ad.getVideos().get(0);
            creative.setVideoUrl(videoRes.getUrl());
            creative.setDuration(videoRes.getDuration());
            if (ObjectUtil.isNotEmpty(videoRes.getCover())) {
                imgs.add(videoRes.getCover().getUrl());
            }
        }

        if (ObjectUtil.isEmpty(creative.getWidth()) || ObjectUtil.isEmpty(creative.getHeight())){
            creative.setHeight(ObjectUtil.isNotEmpty(ad.getHeight()) ? ad.getHeight().intValue() : 0);
            creative.setWidth(ObjectUtil.isNotEmpty(ad.getWidth()) ? ad.getWidth().intValue() : 0);
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImptk(), YongQiMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClicktk(), YongQiMacroTypeEnum.mappingResult()));

        //判断是否下载地址
        if (StringUtils.hasText(creative.getAppPkg())){
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getDownloadtk(), YongQiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getDownloadedtk(), YongQiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getInstalltk(), YongQiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getInstalledtk(), YongQiMacroTypeEnum.mappingResult()));
        }
        //判断是否dp唤起
        if (StringUtils.hasText(creative.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDeeplinktk(), YongQiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, ad.getDeeplinkfailtk(), YongQiMacroTypeEnum.mappingResult()));
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

    public static void main(String[] args) {

        System.out.println(AesUtil.encryptBase64Encode("12.0", "aes128ecb1234567"));
    }
}
