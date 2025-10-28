package com.dezhong.adx.rtb.manager.yixin;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.yixin.enums.*;
import com.dezhong.adx.rtb.manager.yixin.req.YiXinReq;
import com.dezhong.adx.rtb.manager.yixin.req.bean.YiXinAdRequestDeviceReq;
import com.dezhong.adx.rtb.manager.yixin.req.bean.YiXinAdRequestImpReq;
import com.dezhong.adx.rtb.manager.yixin.req.bean.YiXinAdRequestUserReq;
import com.dezhong.adx.rtb.manager.yixin.res.bean.YiXinAdResponseAdRes;
import com.dezhong.adx.rtb.manager.yixin.res.bean.YiXinDataObjectRes;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/**
 * @author Szl
 * @date 2022/4/20 18:12
 */
@Slf4j
@Component
public class YiXinParamAdapter extends BasicParamAdapter<YiXinReq, YiXinDataObjectRes> {
    public YiXinParamAdapter() {
        mappingResult = YiXinMacroTypeEnum.mappingResult();
    }

    @Override
    public YiXinReq getRequest(BidRequest bidRequest, Slot slot) {
        for (Imp imp : bidRequest.getImp()) {
            Integer bidfloor = null;
            if (slot.getDspSettlementType() != null && slot.getDspSettlementType() == 2) {
                // 没带价格不请求
                if (imp.getBidfloor() == 0) {
                    continue;
                }else{
                    bidfloor = imp.getBidfloor() + imp.getRofit();
                }
            }
            YiXinReq yiXinReq = YiXinReq.builder()
                    .adid(Long.parseLong(slot.getDspSlotCode()))
                    .adRequestUser(setUser(bidRequest.getUser()))
                    .adRequestDevice(setDevice(bidRequest.getDevice()))
                    .adRequestImp(setImp(bidRequest.getDevice(), imp, bidRequest.getApp(),bidfloor))
                    .build();
            yiXinReq.setBidfloor(imp.getBidfloor());
            yiXinReq.setRofit(imp.getRofit());
            yiXinReq.setImpid(imp.getId());
            yiXinReq.setTagid(imp.getTagid());

            return yiXinReq;
        }

        return null;
    }

    /**
     * 手动设置 user实体
     *
     * @param user User
     * @return YiXinAdRequestUserReq
     */
    private YiXinAdRequestUserReq setUser(User user) {
        if (ObjectUtils.isNotEmpty(user)) {
            return YiXinAdRequestUserReq.builder()
                    .uid(StringUtils.hasText(user.getId()) ? user.getId() : "")
                    .sex(StringUtils.hasText(user.getGender()) ? "M".equals(user.getGender()) ? 1 : 2 : 2)
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 device实体
     *
     * @param device Device
     * @return YiXinAdRequestDeviceReq
     */
    private YiXinAdRequestDeviceReq setDevice(Device device) {
        if (ObjectUtils.isNotEmpty(device)) {
            YiXinAdRequestDeviceReq deviceReq = YiXinAdRequestDeviceReq.builder()
                    .type(YiXinDeviceTypeEnum.match(device.getDevicetype()))
                    .ua(device.getUa())
                    .ip(device.getIp())
                    .brand(device.getMake())
                    .model(device.getModel())
                    .os(YiXinOsTypeEnum.match(device.getOs()))
                    .os_version(device.getOsv())
                    .network(YiXinConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .sw(device.getW())
                    .sh(device.getH())
                    .sa(device.getPpi() != null ? device.getPpi().doubleValue() : 0)
                    .sppi(device.getDip() != null ? device.getDip().intValue() : 0)
                    .ori(YiXinOrientationEnum.match(device.getOrientation()))
                    .operator(YiXinCarrierTypeReqEnum.match(device.getCarrier()))
//                    .mnc()
//                    .mcc()
//                    .iso()
                    .maker(device.getMake())
//                    .js()
                    .imsi(device.getImsi())
                    .boot_mark(device.getBootmark())
                    .update_mark(device.getUpdatemark())
                    .lat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00")
                    .lon(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00")
//                    .aaid()
                    .caid(device.getCaid())
//                    .ll()
//                    .llt()
//                    .llp()
//                    .app_package_name()
                    .imei(device.getDid())
                    .imei_md5(device.getDidmd5())
                    .idfa(device.getIdfa())
                    .idfa_md5(device.getIdfamd5())
                    .oaid(device.getOaid())
                    .oaid_md5(device.getOaidmd5())
//                    .sn()
                    .anid(device.getDpid())
                    .anid_md5(device.getDpidmd5())
                    .mac(device.getMac())
                    .mac_md5(device.getMacmd5())
                    .android_version(device.getOsl())
                    .sys_version(device.getRomv())
                    .device_start_sec(device.getBootmark())
                    .device_name_md5(device.getDevice_name_md5())
                    .device_machine(device.getModel())
                    .system_update(device.getUpdatemark())
                    .language("zh")
                    .time_zone(device.getTime_zone())
                    .sys_compiling_time(device.getSyst())
                    .cpu_num(device.getCpu_num())
                    .build();

            if ("1".equals(deviceReq.getOs())) {
                Random r = new Random();
                StringBuilder rs = new StringBuilder();
                for (int i = 0; i < 15; i++) {
                    rs.append(r.nextInt(10));
                }
                deviceReq.setImei(rs.toString());
            }

            return deviceReq;
        }
        return null;
    }

    /**
     * 手动设置 imp实体
     *
     * @param device Device
     * @param imp    Imp
     * @param app    App
     * @return YiXinAdRequestImpReq
     */
    private YiXinAdRequestImpReq setImp(Device device, Imp imp, App app,Integer bidfloor) {
        if (ObjectUtils.isNotEmpty(imp) && ObjectUtils.isNotEmpty(app)) {
            return YiXinAdRequestImpReq.builder()
                    .height(imp.getH())
                    .width(imp.getW())
                    .app_name(app.getName())
                    .app_package_name(app.getBundle())
                    .app_version(app.getVer())
                    .bidfloor(bidfloor)
                    .store_ver(device.getAppstore_ver())
                    .build();
        }
        return null;
    }


    @Override
    public BidResponse getResponse(YiXinReq yiXinReq, YiXinDataObjectRes dataObjectRes, BidRequest bidRequest, Slot slot) {
        YiXinAdResponseAdRes ad = dataObjectRes.getAds().get(0);

        List<Track> tracking = new ArrayList<>();
        //封装图片集合
        List<String> imgs = new ArrayList<>();
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(yiXinReq.getImpid())
                .tagid(yiXinReq.getTagid())
                .slot(slot)
                .rofit(yiXinReq.getRofit())
                .bidPrice(yiXinReq.getBidfloor())
                .build();
        if (slot.getDspSettlementType() != null && (slot.getDspSettlementType() == 0 || slot.getDspSettlementType() == 2)) {
            int price = (ObjectUtils.isNotEmpty(ad.getAdResponseExtra()) ? ObjectUtils.isNotEmpty(ad.getAdResponseExtra().getPrice()) ? ad.getAdResponseExtra().getPrice().intValue() : 0 : 0);
            if (price >= yiXinReq.getBidfloor() + yiXinReq.getRofit() + 1) {
                bidResponse.setBasePrice(Integer.parseInt(String.valueOf(price)));
                bidResponse.setRofit(price - yiXinReq.getBidfloor() - 1);
            } else {
                bidResponse.setBasePrice(price);
            }
        } else {
            bidResponse.setBasePrice(0);
        }
        //此处用实例化，后面还会继续用到
        Creative creative = new Creative();
        creative.setClickUrl(ad.getClk());
        creative.setDeeplink(ad.getDeeplink());
        creative.setTextDesc(ad.getContent());
        creative.setTitle(ad.getTitle());
        ad.getImp_tracks().add("https://adx.yixin.im/api/ads/impress/callback?adid=" + dataObjectRes.getAdid() + "&trace_id=" + ad.getTrace_id());
        ad.getClick_tracks().add("https://adx.yixin.im/api/ads/click/callback?adid=" + dataObjectRes.getAdid() + "&trace_id=" + ad.getTrace_id());
        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImp_tracks(), YiXinMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClick_tracks(), YiXinMacroTypeEnum.mappingResult()));

        //判断是否下载类
        if (CollectionUtil.isNotEmpty(ad.getDwst_tracks())) {
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getDwst_tracks(), YiXinMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getDwcp_tracks(), YiXinMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getInstall_tracks(), YiXinMacroTypeEnum.mappingResult()));
        }
        if (ad.getAd_type() == 1) {
            creative.setAppPkg(ad.getApp_package_name());
            creative.setAppName(ad.getApp_name());
            creative.setAppVersionCode(ad.getApp_version());
            creative.setAppUserRights(ad.getPermission_info());
            creative.setAppPrivacyAgreement(ad.getPrivacy_url());
            creative.setAppPublisher(ad.getCorporation_name());
        }

        //判断是否加载成功
        if (CollectionUtil.isNotEmpty(ad.getLoad_tracks())) {
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getLoad_tracks(), YiXinMacroTypeEnum.mappingResult()));
        }

        if (CollectionUtil.isNotEmpty(ad.getSkip_tracks())) {
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, ad.getLoad_tracks(), YiXinMacroTypeEnum.mappingResult()));
        }

        //判断dp是否吊起成功
        if (StringUtils.hasText(creative.getDeeplink())) {
            List<String> paths = new ArrayList<>();
            paths.addAll(ad.getDp_click_tracks());
            paths.addAll(ad.getDp_up_tracks());
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, paths, YiXinMacroTypeEnum.mappingResult()));
        }

        //判断dp是否吊起失败
        if (CollectionUtil.isNotEmpty(ad.getDp_not_install_trackers())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, ad.getDp_not_install_trackers(), YiXinMacroTypeEnum.mappingResult()));
        }

        if (CollectionUtil.isNotEmpty(ad.getImages())) {
            ad.getImages().forEach(img -> imgs.add(img.getUrl()));
            creative.setWidth(ad.getImages().get(ad.getImages().size() - 1).getW());
            creative.setHeight(ad.getImages().get(ad.getImages().size() - 1).getH());
        } else if (StringUtils.hasText(ad.getVideo_url())) {
            creative.setVideoUrl(ad.getVideo_url());
            creative.setDuration(ad.getDuration());
        }
        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

}
