package com.dezhong.adx.rtb.manager.meitu;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.meitu.enums.*;
import com.dezhong.adx.rtb.manager.meitu.req.MeiTuReq;
import com.dezhong.adx.rtb.manager.meitu.req.bean.*;
import com.dezhong.adx.rtb.manager.meitu.res.MeiTuRes;
import com.dezhong.adx.rtb.manager.meitu.res.bean.MeiTuCreativeRes;
import com.dezhong.adx.rtb.manager.meitu.res.bean.MeiTuMonitorRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.client.utils.URLEncodedUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @author by szl on 2023/1/9 10:48.
 */
@Slf4j
@Component
public class MeiTuParamAdapter extends BasicParamAdapter<MeiTuReq, MeiTuRes> {
//    private Long time;

    public MeiTuParamAdapter() {mappingResult = MeiTuMacroTypeEnum.mappingResult();}

    @Override
    public MeiTuReq getRequest(BidRequest bidRequest, Slot slot) {
        MeiTuConfig meiTuConfig = JSON.parseObject(slot.getDspSlotExt(), MeiTuConfig.class);
        if (ObjectUtil.isEmpty(meiTuConfig)) {
            return null;
        }
        MeiTuReq meiTuReq = MeiTuReq.builder()
                .request_id(getBidId())
                .auth(setAuth(meiTuConfig))
                .device(setDevice(bidRequest.getDevice()))
                .app(setApp(bidRequest.getApp(), meiTuConfig))
                .user(setUser(bidRequest.getUser()))
                .build();
        for (Imp imp : bidRequest.getImp()) {
            meiTuReq.setAd_slot(setAdSlot(imp, slot));
            meiTuReq.setBidfloor(imp.getBidfloor());
            meiTuReq.setRofit(imp.getRofit());
            meiTuReq.setImpid(imp.getId());
            meiTuReq.setTagid(imp.getTagid());
            return meiTuReq;
        }
        return null;
    }

    private MeiTuUserReq setUser(User user){
        if (ObjectUtil.isNotEmpty(user)){
            return MeiTuUserReq.builder()
                    .age(getAge(user.getYob()))
                    .gender(StringUtils.hasText(user.getGender()) ? "F".equals(user.getGender()) ? 1 : "M".equals(user.getGender()) ? 2 : 0 : 0)
                    .build();
        }
        return MeiTuUserReq.builder()
                .age(0)
                .gender(0)
                .build();
    }

    private Integer getAge(Integer year) {
        if (ObjectUtil.isNotEmpty(year) && year > 0) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy");
            Date date = new Date();
            int age = Integer.parseInt(sdf.format(date)) - year;
            return (age > 200 || age < 0) ? 0 : age;
        }
        return 0;
    }

    /**
     * 手动设置 广告实体
     *
     * @param imp  Imp
     * @param slot Slot
     * @return MeiTuAdSlotReq
     */
    private MeiTuAdSlotReq setAdSlot(Imp imp, Slot slot) {
        if (ObjectUtil.isNotEmpty(imp) && ObjectUtil.isNotEmpty(slot)) {
            MeiTuAdSlotReq meiTuAdSlotReq = MeiTuAdSlotReq.builder()
                    .id(slot.getDspSlotCode())
                    .ad_width(imp.getW())
                    .ad_height(imp.getH())
                    .bid_floor(0)
                    .build();
            if(Objects.equals(slot.getDspSettlementType(),2)){
                meiTuAdSlotReq.setBid_floor(imp.getBidfloor() + imp.getRofit());
            }
            return meiTuAdSlotReq;
        }
        return null;
    }

    /**
     * 手动设置 app实体
     *
     * @param app         App
     * @param meiTuConfig MeiTuConfig
     * @return MeiTuAppReq
     */
    private MeiTuAppReq setApp(App app, MeiTuConfig meiTuConfig) {
        if (ObjectUtil.isNotEmpty(app)) {
            return MeiTuAppReq.builder()
                    .id(meiTuConfig.getApp_id())
                    .name(app.getName())
                    .package_name(app.getBundle())
                    .version(app.getVer())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 Device 实体
     *
     * @param device Device
     * @return MeiTuDeviceReq
     */
    private MeiTuDeviceReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return MeiTuDeviceReq.builder()
                    .device_type(MeiTuDeviceTypeEnum.match(device.getDevicetype()))
                    .brand(device.getMake())
                    .model(device.getModel())
                    .mac(device.getMac())
                    .idfa(device.getIdfa())
                    .idfv(device.getIdfv())
                    .imei(device.getDid())
                    .oaid(device.getOaid())
                    .android_id(device.getDpid())
                    .screen_height(device.getH())
                    .screen_width(device.getW())
                    .os_type(MeiTuOsTypeEnum.match(device.getOs()))
                    .os_version(device.getOsv())
                    .language(StringUtils.hasText(device.getLanguage()) ? device.getLanguage() : "zh")
                    .user_agent(device.getUa())
                    .ip(device.getIp())
                    .connect_type(MeiTuConnectionTypeEnum.match(device.getConnectiontype()))
                    .carrier(setCarrier(device.getCarrier()))
                    .timezone(getTimeZone())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 carrier 实体
     *
     * @param carrier CarrierTypeEnum
     * @return MeiTuCarrierReq
     */
    public MeiTuCarrierReq setCarrier(CarrierTypeEnum carrier) {
        if (ObjectUtil.isNotEmpty(carrier)) {
            return MeiTuCarrierReq.builder()
                    .name(MeiTuCarrierTypeNameReqEnum.match(carrier))
                    .type(MeiTuCarrierTypeReqEnum.match(carrier))
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 Auth 令牌实体
     *
     * @param meiTuConfig meiTuConfig
     * @return MeiTuAuthReq
     */
    private MeiTuAuthReq setAuth(MeiTuConfig meiTuConfig) {
        MeiTuAuthReq meiTuAuthReq = MeiTuAuthReq.builder()
                .id(meiTuConfig.getAuth_id())
                .timestamp((int) (System.currentTimeMillis() / 1000))
                .build();
        String toKen = meiTuAuthReq.getId() + "_" + meiTuConfig.getApp_id() + "_" + meiTuAuthReq.getTimestamp() + "_" + meiTuConfig.getPrivKey();
        meiTuAuthReq.setToken(DigestUtils.md5DigestAsHex(toKen.getBytes(StandardCharsets.UTF_8)));

        return meiTuAuthReq;
    }

    @Override
    public BidResponse getResponse(MeiTuReq req, MeiTuRes res, BidRequest bidRequest, Slot slot) {
        MeiTuCreativeRes creativeRes = res.getImpression().getCreative();
        MeiTuMonitorRes meiTuMonitorRes = creativeRes.getMonitor();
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
                .basePrice(ObjectUtil.isNotEmpty(res.getImpression()) ? res.getImpression().getEcpm() : 0)
                .build();

        Creative creative = Creative.builder()
                .title(creativeRes.getTitle())
                .textDesc(creativeRes.getDescription())
                .build();

        if (res.getImpression().getAd_target().equals(4)){
            creative.setClickUrl(creativeRes.getApp().getDownload_url());
            creative.setDeeplink(creativeRes.getDeeplink_url());
        }else if (res.getImpression().getAd_target().equals(3)){
            creative.setClickUrl(creativeRes.getLanding_url());
            creative.setDeeplink(creativeRes.getDeeplink_url());
        }else if (res.getImpression().getAd_target().equals(2)){
            creative.setClickUrl(creativeRes.getApp().getDownload_url());
        }else {
            creative.setClickUrl(creativeRes.getLanding_url());
        }

        if (ObjectUtil.isNotEmpty(creativeRes.getApp())){
            creative.setAppName(creativeRes.getApp().getName());
            creative.setAppPkg(creativeRes.getApp().getPackagex());
            creative.setAppVersionCode(creativeRes.getApp().getVersion());
            creative.setAppIconUrl(creativeRes.getApp().getApp_icon_url());
            creative.setAppPublisher(creativeRes.getApp().getApp_developer());
            creative.setAppPrivacyAgreement(creativeRes.getApp().getApp_privacy_policy_url());
        }
        if (ObjectUtil.isNotEmpty(creativeRes.getVideo())){
            creative.setVideoUrl(creativeRes.getVideo().getUrl());
            creative.setVideoSize(creativeRes.getVideo().getSize().longValue());
            creative.setVideoHeight(creativeRes.getVideo().getHeight());
            creative.setVideoWidth(creativeRes.getVideo().getWidth());
            creative.setDuration(creativeRes.getVideo().getDuration());
        }
        if (ObjectUtil.isNotEmpty(creativeRes.getImage())){
            imgs.add(creativeRes.getImage().getUrl());
            creative.setWidth(creativeRes.getImage().getWidth());
            creative.setHeight(creativeRes.getImage().getHeight());
        }
        if (CollectionUtil.isNotEmpty(creativeRes.getImage_list())){
            imgs.addAll(creativeRes.getImage_list());
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP, macroReplace(meiTuMonitorRes.getShow_url(), bidRequest, EventTypeEnum.IMP), MeiTuMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, macroReplace(meiTuMonitorRes.getClick_url(), bidRequest, EventTypeEnum.CLICK), MeiTuMacroTypeEnum.mappingResult()));

        if (StringUtils.hasText(creative.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, DpFail(macroReplace(meiTuMonitorRes.getDeeplink_open_url(), bidRequest, EventTypeEnum.DP_FAIL)), MeiTuMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, DpSucc(macroReplace(meiTuMonitorRes.getDeeplink_open_url(), bidRequest, EventTypeEnum.DP_SUCC)), MeiTuMacroTypeEnum.mappingResult()));
        }

        //判断是否下载类
        if (StringUtils.hasText(creative.getAppPkg())){
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, macroReplace(meiTuMonitorRes.getDownload_begin_url(), bidRequest, EventTypeEnum.DOWN_START), MeiTuMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, macroReplace(meiTuMonitorRes.getDownload_succ_url(), bidRequest, EventTypeEnum.DOWN_END), MeiTuMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, macroReplace(meiTuMonitorRes.getInstall_begin_url(), bidRequest, EventTypeEnum.INSTALL_START), MeiTuMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, macroReplace(meiTuMonitorRes.getInstall_succ_url(), bidRequest, EventTypeEnum.INSTALL_END), MeiTuMacroTypeEnum.mappingResult()));
        }

        if (!creative.getClickUrl().contains(".apk") && !creative.getClickUrl().contains("apps.apple.com")){
            creative.setAppPkg(null);
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

    private String getTimeZone() {
        TimeZone localTimeZone = TimeZone.getDefault();
        int rawOffset = localTimeZone.getRawOffset();
        String symbol = "+";
        if (rawOffset < 0) {
            symbol = "-";
        }
        rawOffset = Math.abs(rawOffset);
        int offsetHore = rawOffset / 3600000;
        int offsetMinute = rawOffset % 3600000 / 60000;
        String hour = String.format("%1$02d", offsetHore);
        String minute = String.format("%1$02d", offsetMinute);
        return "GMT" + symbol + hour + ":" + minute;
    }

    private List<String> macroReplace(List<String> urls, BidRequest bidRequest, EventTypeEnum eventTypeEnum){
        List<String> newUrls = new ArrayList<>();
        if (ObjectUtil.isEmpty(bidRequest) && ObjectUtil.isEmpty(bidRequest.getDevice())){
            return urls;
        }
        Device device = bidRequest.getDevice();

        String os = String.valueOf(MeiTuOsTypeEnum.match(device.getOs()) - 1);
        urls.forEach(url -> {
            try {
                String didMd5 = "__IMEI__";
                String oaid = "__OAID__";
                String mac = "__MAC__";
                String androidId = "__ANDROIDID__";
                if (StringUtils.hasText(device.getDidmd5()) && device.getDidmd5().length() == 32){
                    didMd5 = device.getDidmd5();
                }else if (StringUtils.hasText(device.getDid())){
                    didMd5 = DigestUtils.md5DigestAsHex(device.getDid().getBytes(StandardCharsets.UTF_8));
                }
                if (StringUtils.hasText(device.getOaidmd5()) && device.getOaidmd5().length() == 32){
                    oaid = device.getOaidmd5();
                }else if (StringUtils.hasText(device.getOaid())){
                    oaid = DigestUtils.md5DigestAsHex(device.getOaid().getBytes(StandardCharsets.UTF_8));
                }
                if (StringUtils.hasText(device.getMacmd5()) && device.getMacmd5().length() == 32){
                    mac = device.getMacmd5();
                }else if (StringUtils.hasText(device.getMac())){
                    mac = DigestUtils.md5DigestAsHex(device.getMac().getBytes(StandardCharsets.UTF_8));
                }
                if (StringUtils.hasText(device.getDpidmd5()) && device.getDpidmd5().length() == 32){
                    androidId = device.getDpidmd5();
                }else if (StringUtils.hasText(device.getDpid())){
                    androidId = DigestUtils.md5DigestAsHex(device.getDpid().getBytes(StandardCharsets.UTF_8));
                }
//                if (eventTypeEnum.equals(EventTypeEnum.IMP)){
//                    time = (System.currentTimeMillis() / 1000);
//                }else if (eventTypeEnum.equals(EventTypeEnum.CLICK)){
//                    time = time + 2;
//                }else if (eventTypeEnum.equals(EventTypeEnum.DP_SUCC)){
//
//                }else if (eventTypeEnum.equals(EventTypeEnum.DP_FAIL)){
//
//                }else if (eventTypeEnum.equals(EventTypeEnum.DOWN_START)){
//
//                }else if (eventTypeEnum.equals(EventTypeEnum.DOWN_END)){
//                    time = time + 7;
//                }else if (eventTypeEnum.equals(EventTypeEnum.INSTALL_START)){
//                    time = time + 2;
//                }else if (eventTypeEnum.equals(EventTypeEnum.INSTALL_END)){
//                    time = time + 7;
//                }
//                .replace("__TIMESTAMP__", String.valueOf(time))
                newUrls.add(url.replace("__OS__", StringUtils.hasText(os) ? os : "__OS__").replace("__IMEI__", didMd5).replace("__OAID__", oaid).replace("__MAC__", mac)
                        .replace("__IDFA__", StringUtils.hasText(device.getIdfa()) ? device.getIdfa() : "__IDFA__").replace("__IDFV__", StringUtils.hasText(device.getIdfv()) ? device.getIdfv() : "__IDFV__")
                        .replace("__IP__", StringUtils.hasText(device.getIp()) ? device.getIp() : "__IP__").replace("__ANDROIDID__", androidId)
                        .replace("__TERM__", StringUtils.hasText(device.getModel()) ? URLEncoder.encode(device.getModel(), "UTF-8") : "__TERM__"));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        });
        return newUrls;
    }

    private List<String> DpSucc(List<String> urls){
        List<String> newUrls = new ArrayList<>();
        urls.forEach(url -> {
            newUrls.add(url.replace("__DP_RESULT__", "0"));
        });
        return newUrls;
    }

    private List<String> DpFail(List<String> urls){
        List<String> newUrls = new ArrayList<>();
        urls.forEach(url -> {
            newUrls.add(url.replace("__DP_RESULT__", "1"));
        });
        return newUrls;
    }
}
