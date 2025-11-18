package com.dezhong.adx.rtb.manager.jinyimu;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.jinyimu.enums.*;
import com.dezhong.adx.rtb.manager.jinyimu.req.JinYiMuReq;
import com.dezhong.adx.rtb.manager.jinyimu.req.bean.*;
import com.dezhong.adx.rtb.manager.jinyimu.res.JinYiMuRes;
import com.dezhong.adx.rtb.manager.jinyimu.res.bean.JinYiMuAdRes;
import com.dezhong.adx.rtb.manager.jinyimu.res.bean.JinYiMuAdmRes;
import com.dezhong.adx.rtb.manager.jinyimu.res.bean.JinYiMuAppInfoRes;
import com.dezhong.adx.rtb.manager.jinyimu.res.bean.JinYiMuTrackingEventsRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * @author Szl Create on 2022/08/22 12:07
 */
@Slf4j
@Component
public class JinYiMuParamAdapter extends BasicParamAdapter<JinYiMuReq, JinYiMuRes> {

    public JinYiMuParamAdapter() {
        mappingResult = JinYiMuMacroTypeEnum.mappingResult();
    }

    @Override
    public JinYiMuReq getRequest(BidRequest bidRequest, Slot slot) {
        JinYiMuReq jinYiMuReq = JinYiMuReq.builder()
                .id(getBidId())
                .ver("2.4.5")
                .app(setApp(bidRequest.getApp()))
                .device(setDevice(bidRequest.getDevice()))
                .ext(setExt())
                .build();
        for (Imp imp : bidRequest.getImp()) {
            jinYiMuReq.setImp(Collections.singletonList(setImp(imp, slot)));

            jinYiMuReq.setBidfloor(imp.getBidfloor());
            jinYiMuReq.setRofit(imp.getRofit());
            jinYiMuReq.setImpid(imp.getId());
            jinYiMuReq.setTagid(imp.getTagid());
            return jinYiMuReq;
        }
        return null;
    }

    /**
     * 手动设置 拓展实体
     *
     * @return JinYiMuExtReq
     */
    private JinYiMuExtReq setExt() {
        return JinYiMuExtReq.builder()
                .issecure(true)
                .isdeeplink(true)
                .iswxmini(false)
                .ismacro(true)
                .isquickapp(true)
                .isv2download(false)
                .isuniversallink(true)
                .build();
    }

    /**
     * 手动设置 设备类
     *
     * @param device Device
     * @return JinYiMuDeviceReq
     */
    private JinYiMuDeviceReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return JinYiMuDeviceReq.builder()
                    .ua(device.getUa())
                    .geo(JinYiMuGeoReq.builder()
                            .lat(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                            .lon(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                            .build())
                    .ip(device.getIp())
                    .devicetype(JinYiMuDeviceTypeEnum.match(device.getDevicetype()))
                    .make(device.getMake().toLowerCase(Locale.ROOT))
                    .brand(device.getMake().toLowerCase(Locale.ROOT))
                    .model(device.getModel().toLowerCase(Locale.ROOT))
                    .os(JinYiMuOsTypeEnum.match(device.getOs()))
                    .osv(device.getOsv())
                    .h(device.getH())
                    .w(device.getW())
                    .ppi(device.getPpi())
                    .carrier(JinYiMuCarrierTypeReqEnum.match(device.getCarrier()))
                    .connectiontype(JinYiMuConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .imei(device.getDid())
                    .imeimd5(device.getDidmd5())
                    .androidid(device.getDpid())
                    .idfa(device.getIdfa())
                    .idfamd5(device.getIdfamd5())
                    .caid(device.getCaid())
                    .caidver(device.getCaid_version())
                    .mac(device.getMac())
                    .imsi(device.getImsi())
                    .oaid(device.getOaid())
                    .oaidmd5(device.getOaidmd5())
                    .romversion(device.getRomv())
                    .cpunum(ObjectUtil.isNotEmpty(device.getCpu_num()) ? device.getCpu_num().toString() : "")
                    .ssid(device.getSsid())
                    .appstorever(device.getAppstore_ver())
                    .bootmark(device.getBootmark())
                    .updatemark(device.getUpdatemark())
                    .caidmd5(StringUtils.hasText(device.getCaid()) ? DigestUtils.md5DigestAsHex(device.getCaid().getBytes(StandardCharsets.UTF_8)) : null)
                    .sysinittime(device.getSystem_init_time())
                    .hardwaremachine(device.getHardware_machine())
                    .hardwaremodel(device.getHardware_model())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 app实体
     *
     * @param app App
     * @return JinYiMuAppReq
     */
    private JinYiMuAppReq setApp(App app) {
        if (ObjectUtil.isNotEmpty(app)) {
            return JinYiMuAppReq.builder()
                    .bundle(app.getBundle())
                    .name(app.getName())
                    .ver(app.getVer())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 imp实体
     *
     * @param imp  Imp
     * @param slot Slot
     * @return JinYiMuImpReq
     */
    private JinYiMuImpReq setImp(Imp imp, Slot slot) {
        if (ObjectUtil.isNotEmpty(imp) && ObjectUtil.isNotEmpty(slot)) {
            return JinYiMuImpReq.builder()
                    .tagid(slot.getDspSlotCode())
                    .bidfloor(imp.getBidfloor() + imp.getRofit())
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(JinYiMuReq req, JinYiMuRes res, BidRequest bidRequest, Slot slot) {
        JinYiMuAdRes ad = res.getAd();
        JinYiMuAdmRes adm = ad.getAdm();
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
                .appName(ad.getAppname())
                .appPkg(ad.getBundle())
                .clickUrl(StringUtils.hasText(adm.getLdp()) ? adm.getLdp() : StringUtils.hasText(adm.getDownloadurl()) ? adm.getDownloadurl() : StringUtils.hasText(adm.getUniversallink()) ? adm.getUniversallink() : "")
                .deeplink(adm.getDeeplink())
                .title(adm.getTitle())
                .textDesc(adm.getDesc())
                .build();

        if (ObjectUtil.isNotEmpty(ad.getAppinfo())) {
            JinYiMuAppInfoRes appInfo = ad.getAppinfo();
            creative.setAppPublisher(appInfo.getDeveloper());
            creative.setAppVersionCode(appInfo.getVer());
            creative.setAppUserRights(appInfo.getPermissionurl());
            creative.setAppPrivacyAgreement(appInfo.getPrivacyurl());
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP, adm.getImptrackers(), JinYiMuMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, adm.getClicktrackers(), JinYiMuMacroTypeEnum.mappingResult()));

        //判断是否下载类
        if (CollectionUtil.isNotEmpty(adm.getStartdownload())) {
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, adm.getStartdownload(), JinYiMuMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, adm.getFinishdownload(), JinYiMuMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, adm.getStartinstall(), JinYiMuMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, adm.getFinishinstall(), JinYiMuMacroTypeEnum.mappingResult()));
        }
        //判断是否唤起
        if (StringUtils.hasText(adm.getDeeplink())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, adm.getDeeplinktrackers(), JinYiMuMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, adm.getDeeplinkfails(), JinYiMuMacroTypeEnum.mappingResult()));
        }

        if (StringUtils.hasText(adm.getImgurl())) {
            imgs.add(adm.getImgurl());
            creative.setWidth(adm.getW());
            creative.setHeight(adm.getH());
        }
        if (StringUtils.hasText(adm.getImgurl_2())) {
            imgs.add(adm.getImgurl_2());
            creative.setWidth(adm.getW());
            creative.setHeight(adm.getH());
        }
        if (StringUtils.hasText(adm.getImgurl_3())) {
            imgs.add(adm.getImgurl_3());
            creative.setWidth(adm.getW());
            creative.setHeight(adm.getH());
        }

        if (StringUtils.hasText(adm.getVideourl())) {
            creative.setVideoUrl(adm.getVideourl());
            creative.setDuration(adm.getDuration());
            creative.setVideoWidth(adm.getW());
            creative.setVideoHeight(adm.getH());

            if (ObjectUtil.isNotEmpty(adm.getEventTrackers())) {
                JinYiMuTrackingEventsRes tr = adm.getEventTrackers();
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, tr.getStart(), JinYiMuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, tr.getFirstQuartile(), JinYiMuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, tr.getMidPoint(), JinYiMuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, tr.getThirdQuartile(), JinYiMuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, tr.getComplete(), JinYiMuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, tr.getPause(), JinYiMuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, tr.getSkip(), JinYiMuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, tr.getMute(), JinYiMuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, tr.getUnmute(), JinYiMuMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, tr.getCloseLinear(), JinYiMuMacroTypeEnum.mappingResult()));

            }
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

    public static void main(String[] args) {
        String aa = "asdDSA";
        System.out.println(aa.toLowerCase(Locale.ROOT));
    }
}
