package com.dezhong.adx.rtb.manager.xingyunnew;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.xingyunnew.enums.XingYunNewCarrierTypeReqEnum;
import com.dezhong.adx.rtb.manager.xingyunnew.enums.XingYunNewConnectionTypeReqEnum;
import com.dezhong.adx.rtb.manager.xingyunnew.enums.XingYunNewMacroTypeEnum;
import com.dezhong.adx.rtb.manager.xingyunnew.enums.XingYunNewOsTypeEnum;
import com.dezhong.adx.rtb.manager.xingyunnew.req.XingYunNewReq;
import com.dezhong.adx.rtb.manager.xingyunnew.res.XingYunNewBidRes;
import com.dezhong.adx.rtb.manager.xingyunnew.res.XingYunNewRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author by szl on 2023/8/28 11:30.
 */
@Component
public class XingYunNewParamAdapter extends BasicParamAdapter<XingYunNewReq, XingYunNewRes> {
    public XingYunNewParamAdapter() {
        mappingResult = XingYunNewMacroTypeEnum.mappingResult();
    }

    @Override
    public XingYunNewReq getRequest(BidRequest bidRequest, Slot slot) {

        if (ObjectUtil.isEmpty(bidRequest.getDevice())) {
            return null;
        }
        Device device = bidRequest.getDevice();
        App app = bidRequest.getApp();

        XingYunNewReq xingYunNewReq = XingYunNewReq.builder()
                .req_id(getBidId())
                .version("1.3.7")
                .imei(StringUtils.hasText(device.getDid()) ? device.getDid() : StringUtils.hasText(device.getIdfa()) ? device.getIdfa() : null)
                .imei_md5(StringUtils.hasText(device.getDidmd5()) ? device.getDidmd5() : StringUtils.hasText(device.getIdfamd5()) ? device.getIdfamd5() : null)
                .oaid(device.getOaid())
                .oaid_md5(device.getOaidmd5())
                .android_id(device.getDpid())
                .android_id_md5(device.getDpidmd5())
                .caid(device.getCaid())
                .idfv(device.getIdfv())
                .idfv_md5(device.getIdfamd5())
                .openudid(device.getOpenudid())
                .app_name(app.getName())
                .app_package(app.getBundle())
                .app_version(app.getVer())
                .ip(device.getIp())
                .user_agent(device.getUa())
                .mac(device.getMac())
                .model(device.getModel())
                .brand(device.getMake())
                .os_type(XingYunNewOsTypeEnum.match(device.getOs()))
                .os_version(device.getOsv())
                .device_width(device.getW())
                .device_height(device.getH())
                .dpi(ObjectUtil.isNotEmpty(device.getPpi()) ? device.getPpi() : 1)
                .density(ObjectUtil.isNotEmpty(device.getDip()) ? device.getDip().floatValue() : 1)
                .network(XingYunNewCarrierTypeReqEnum.match(device.getCarrier()))
                .connection_type(XingYunNewConnectionTypeReqEnum.match(device.getConnectiontype()))
                .longitude(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                .latitude(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                .sys_name(device.getDevice_name_md5())
                .sys_time_zone(device.getTime_zone())
                .sys_boot_time(device.getDevice_start_sec())
                .sys_update_time(device.getSystem_update_sec())
                .sys_memory_size(ObjectUtil.isNotEmpty(device.getMem_total()) ? (int) (device.getMem_total() / 1024 / 1024) : null)
                .sys_disk_size(ObjectUtil.isNotEmpty(device.getDisk_total()) ? (int) (device.getDisk_total() / 1024 / 1024) : null)
                .sys_cpu_freq(ObjectUtil.isNotEmpty(device.getCpu_num()) ? device.getCpu_num().floatValue() : null)
                .hw_hms(device.getHmscore())
                .sys_country(device.getCountry())
                .sys_language(device.getLanguage())
                .sys_hardware_model(device.getHardware_model())
                .sys_hardware_version(device.getHardware_machine())
                .appstore_version(device.getAppstore_ver())
                .boot_mark(device.getBootmark())
                .update_mark(device.getUpdatemark())
                .build();

        for (Imp imp : bidRequest.getImp()) {
            xingYunNewReq.setBid_floor(imp.getBidfloor() + imp.getRofit() + 1);
            xingYunNewReq.setBidfloor(imp.getBidfloor());
            xingYunNewReq.setRofit(imp.getRofit());
            xingYunNewReq.setImpid(imp.getId());
            xingYunNewReq.setTagid(imp.getTagid());
            return xingYunNewReq;
        }

        return null;
    }

    @Override
    public BidResponse getResponse(XingYunNewReq req, XingYunNewRes res, BidRequest bidRequest, Slot slot) {
        XingYunNewBidRes ad = res.getBids().get(0);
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
                .nurl(ad.getWin_notice())
                .build();

        Creative creative = Creative.builder()
                .title(ad.getTitle())
                .textDesc(ad.getDesc())
                .deeplink(ad.getDeeplink_url())
                .clickUrl(ad.getUrl())
                .mini_program_id(ad.getApplet_id())
                .mini_program_path(ad.getApplet_path())
                .appPkg(ad.getApp_package())
                .appName(ad.getApp_name())
                .build();


        if (CollectionUtil.isNotEmpty(ad.getImage_urls())) {
            imgs.addAll(ad.getImage_urls());
            creative.setWidth(ad.getWidth());
            creative.setHeight(ad.getHeight());
        }
        if (StringUtils.hasText(ad.getImage_url())) {
            imgs.add(ad.getImage_url());
            creative.setWidth(ad.getWidth());
            creative.setHeight(ad.getHeight());
        }
        if (StringUtils.hasText(ad.getVideo_url())) {
            creative.setVideoUrl(ad.getVideo_url());
            creative.setVideoSize(ad.getVideo_size());
            creative.setVideoWidth(ad.getWidth());
            creative.setVideoHeight(ad.getHeight());

            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, ad.getVideo_start_urls(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, ad.getVideo_quarter_urls(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, ad.getVideo_half_urls(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, ad.getVideo_three_quarters_urls(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, ad.getVideo_end_urls(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, ad.getVideo_mute_urls(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, ad.getVideo_unmute_urls(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, ad.getVideo_skip_urls(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, ad.getVideo_close_urls(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, ad.getVideo_pause_urls(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, ad.getVideo_resume_urls(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, ad.getVideo_fullscreen_urls(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNFULL, ad.getVideo_exit_fullscreen_urls(), XingYunNewMacroTypeEnum.mappingResult()));
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getShow_urls(), XingYunNewMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClick_urls(), XingYunNewMacroTypeEnum.mappingResult()));

        if (StringUtils.hasText(creative.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDeeplink_report(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, ad.getDeeplink_fail_urls(), XingYunNewMacroTypeEnum.mappingResult()));
        }

        if (StringUtils.hasText(creative.getAppPkg())){
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getStart_download_urls(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getFinish_download_urls(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getStart_install_urls(), XingYunNewMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getFinish_install_urls(), XingYunNewMacroTypeEnum.mappingResult()));
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
