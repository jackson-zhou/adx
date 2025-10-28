package com.dezhong.adx.rtb.manager.youdao;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.youdao.enums.YouDaoConnectionTypeReqEnum;
import com.dezhong.adx.rtb.manager.youdao.enums.YouDaoDctReqEnum;
import com.dezhong.adx.rtb.manager.youdao.enums.YouDaoMacroTypeEnum;
import com.dezhong.adx.rtb.manager.youdao.enums.YouDaoOrientationEnum;
import com.dezhong.adx.rtb.manager.youdao.req.YouDaoReq;
import com.dezhong.adx.rtb.manager.youdao.res.YouDaoRes;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.*;

/**
 * @author by cjf on 2021/11/13.
 */
@Component
public class YouDaoParamAdapter extends BasicParamAdapter<YouDaoReq, YouDaoRes> {


    public YouDaoParamAdapter() {
        mappingResult = YouDaoMacroTypeEnum.mappingResult();
    }

    @Override
    public YouDaoReq getRequest(BidRequest bidRequest, Slot slot) {
        Device device = bidRequest.getDevice();
        for (Imp imp : bidRequest.getImp()) {
            String lla = "10米";
            String llp = "f";
            String wifi = StringUtils.hasText(device.getMac()) ? device.getMac() : "02:00:00:00:00:00" + "," + device.getSsid();
            String udid = StringUtils.hasText(device.getDpid()) ? device.getDpid() : device.getIdfa();
            String ll = device.getGeo().getLon() + "," + device.getGeo().getLat();
            String mcc = device.getCarrier() == CarrierTypeEnum.UNKNOWN ? "" : device.getCarrier().getIndex().toString().substring(0, 3);
            String mnc = device.getCarrier() == CarrierTypeEnum.UNKNOWN ? "" : device.getCarrier().getIndex().toString().substring(3);

            if (device.getGeo().getLon() != null) {
                String str = device.getGeo().getLon() + "";
                int len = str.length() - (str.indexOf(".") + 1);
                if (len == 3) {
                    lla = "100米";
                }
            }
            if (device.getGeo().getType() != null) {
                if (device.getGeo().getType() == 1) {
                    llp = "g";
                } else if (device.getGeo().getType() == 2) {
                    llp = "n";
                }

            }
            YouDaoReq req = YouDaoReq.builder()
                    .id(slot.getDspSlotCode())
                    .av("0.0.0")
                    .ct(YouDaoConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .dct(YouDaoDctReqEnum.match(device.getConnectiontype()))
                    .udid(StringUtils.hasText(udid) ? udid.toUpperCase(Locale.ROOT) : "")
                    .auidmd5(StringUtils.hasText(device.getDpidmd5()) ? device.getDpidmd5().toUpperCase(Locale.ROOT) : "")
                    .imei(device.getDid())
                    .imeimd5(StringUtils.hasText(device.getDidmd5()) ? device.getDidmd5().toUpperCase(Locale.ROOT) : "")
                    .oaid(device.getOaid())
                    .oaid_md5(device.getOaidmd5())
                    .idfa_md5(device.getIdfamd5())
                    .caid(getCaid(device))
                    .rip(device.getIp())
                    .ll(ll)
                    .lla(lla)
                    .llt(device.getGeo().getLlt())
                    .llp(llp)
                    .wifi(wifi)
                    .ran(1)
                    .dn(device.getMake() + "," + device.getModel().toLowerCase())
                    .z(StringUtils.hasText(device.getTime_zone()) ? device.getTime_zone() : "+0800")
                    .osv(device.getOsv())
                    .o(YouDaoOrientationEnum.match(device.getOrientation()))
                    .mcc(mcc)
                    .mnc(mnc)
                    .sc_w(device.getW())
                    .sc_h(device.getH())
                    .sc_ppi(device.getPpi())
                    .sc_a(device.getDip())
                    .romv(device.getRomv())
                    .sysct(device.getSyst())
                    .dst(device.getSystem_init_time())
                    .dut(device.getSystem_update_sec())
                    .dsdt(device.getDevice_start_sec())
                    .cpum(device.getCpu_num())
                    .dname(device.getDevice_name_md5())
                    .iso(device.getCountry())
                    .dlg(device.getLanguage())
                    .rom_t(device.getDisk_total() != null ? device.getDisk_total().toString() : null)
                    .ram_t(device.getMem_total() != null ? device.getMem_total().toString() : null)
                    .z(device.getTime_zone())
                    .spt_mkt("1")
                    .build();
            if (slot.getDspSettlementType() != null && slot.getDspSettlementType() == 2) {
                // 没带价格不请求
                if (imp.getBidfloor() == 0) {
                    continue;
                }
                req.setBidFloor(imp.getBidfloor() + imp.getRofit());
            }
            req.setTagid(imp.getTagid());
            req.setImpid(imp.getId());
            req.setBidfloor(imp.getBidfloor());
            req.setRofit(imp.getRofit());
            return req;
        }
        return null;
    }

    @Override
    public BidResponse getResponse(YouDaoReq req, YouDaoRes ad, BidRequest bidRequest, Slot slot) {
        urlAddRip(ad, req.getRip());
        List<Track> tracking = new ArrayList<>();
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(req.getImpid())
                .crid(ad.getCreativeid()+"")
                .tagid(req.getTagid())
                .bidPrice(req.getBidfloor())
                .rofit(req.getRofit())
                .slot(slot)
                .build();
        Creative creative = Creative.builder()
                .deeplink(ad.getDeeplink())
                .clickUrl(ad.getClk())
                .title(ad.getTitle())
                .textDesc(ad.getText())
                .build();
        if (ad.getEcpm() != null) {
            int price = new BigDecimal(ad.getEcpm().toString()).intValue();
            if (price >= req.getBidfloor() + req.getRofit() + 1) {
                bidResponse.setBasePrice(Integer.parseInt(String.valueOf(price)));
                bidResponse.setRofit(price - req.getBidfloor() - 1);
            } else {
                bidResponse.setBasePrice(price);
            }
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImptracker()));
        if (StringUtils.hasText(ad.getDeeplink())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDpSuccessTrackersList()));
            if (StringUtils.hasText(ad.getDpFailedTrackers())) {
                tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, ad.getDpFailedTrackersList()));
            }
        }
        // 判断是否是下载类
        if (ad.getYdAdType() == 1) {
            creative.setAppName(ad.getAppName());
            creative.setAppPkg(ad.getPackageName());
            if (ObjectUtils.isNotEmpty(ad.getDownloadAppInfo())) {
                creative.setAppPrivacyAgreement(ad.getDownloadAppInfo().getPrivacyPolicy());
                creative.setAppPublisher(ad.getDownloadAppInfo().getDeveloperName());
                creative.setAppVersionName(ad.getDownloadAppInfo().getAppVersion());
                creative.setAppIconUrl(ad.getDownloadAppInfo().getAppIconImage());
            }
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getApkStartDownloadTrackersList()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getApkDownloadTrackersList()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getApkStartInstallTrackersList()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getApkInstallTrackersList()));
        }
        // 设置视频回调
        if (ObjectUtils.isNotEmpty(ad.getVideourl())) {
            Map<Double, List<String>> trackViedeo = new HashMap<>();
            ad.getPlaytrackers().getPlaypercentage().forEach(item -> trackViedeo.put(item.getCheckpoint(), item.getUrls()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, trackViedeo.getOrDefault(0D, null)));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, trackViedeo.getOrDefault(1D, null)));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, ad.getPlaytrackers().getVideoclose()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, ad.getPlaytrackers().getMute()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, ad.getPlaytrackers().getUnmute()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_SUCCESS, ad.getVideoloaded()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_FAIL, ad.getError()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, trackViedeo.getOrDefault(0.25D, null)));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, trackViedeo.getOrDefault(0.5D, null)));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, trackViedeo.getOrDefault(0.75D, null)));
            creative.setVideoUrl(ad.getVideourl());
        }
        // 设置微信回调信息
        if (ObjectUtils.isNotEmpty(ad.getWxMiniProgram())) {
            creative.setMini_program_id(ad.getWxMiniProgram().getAppid());
            creative.setMini_program_path(ad.getWxMiniProgram().getPath());
        }

        // 封装图片类型
        List<String> imgs = new ArrayList<>();
        if (StringUtils.hasText(ad.getIconimage())) {
            creative.setLogoUrl(ad.getIconimage());
        }
        if (StringUtils.hasText(ad.getMainimage())) {
            imgs.add(ad.getMainimage());
        }
        if (StringUtils.hasText(ad.getMainimage1())) {
            imgs.add(ad.getMainimage1());
        }
        if (StringUtils.hasText(ad.getMainimage2())) {
            imgs.add(ad.getMainimage2());
        }
        if (StringUtils.hasText(ad.getMainimage3())) {
            imgs.add(ad.getMainimage3());
        }
        creative.setImgUrl(imgs);
        imgs.removeIf(Objects::isNull);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }


    public void urlAddRip(YouDaoRes ad, String ip) {
        ad.setImptracker(editLink(ad.getImptracker(), ip));
        ad.setClktrackers(editLink(ad.getClktrackers(), ip));
        ad.setDpSuccessTrackersList(editLink(convertList(ad.getDpSuccessTrackers()), ip));
        ad.setDpFailedTrackersList(editLink(convertList(ad.getDpFailedTrackers()), ip));
        ad.setApkStartDownloadTrackersList(editLink(convertList(ad.getApkStartDownloadTrackers()), ip));
        ad.setApkInstallTrackersList(editLink(convertList(ad.getApkInstallTrackers()), ip));
        ad.setApkDownloadTrackersList(editLink(convertList(ad.getApkDownloadTrackers()), ip));
        ad.setApkStartInstallTrackersList(editLink(convertList(ad.getApkStartInstallTrackers()), ip));
    }

    public String editLink(String url, String ip) {
        if (StringUtils.hasText(url) && url.contains("youdao.com")) {
            return url + "&rip=" + ip;
        }
        return url;
    }

    public List<String> editLink(List<String> urls, String ip) {
        if (CollectionUtils.isEmpty(urls)) {
            return urls;
        }
        List<String> newUrls = new ArrayList<>();
        urls.forEach(item -> newUrls.add(editLink(item, ip)));
        return newUrls;
    }

    public List<String> convertList(String url) {
        try {
            if (StringUtils.hasText(url)) {
                return JSON.parseArray(url, String.class);
            }
            return new ArrayList<>();
        } catch (Exception e) {
            return Collections.singletonList(url);
        }
    }

    public String getCaid(Device device) {
        if (CollectionUtils.isEmpty(device.getCaids()) && StringUtils.hasText(device.getCaid())) {
            if (StringUtils.hasText(device.getCaid_version())) {
                return device.getCaid() + "_" + device.getCaid_version();
            }
            return device.getCaid() + "_0";
        } else if (!CollectionUtils.isEmpty(device.getCaids())) {
            StringJoiner result = new StringJoiner(",");
            device.getCaids().forEach(item -> result.add(item.getCaid() + "_" + item.getVersion()));
            return result.toString();
        }
        return null;
    }

}
