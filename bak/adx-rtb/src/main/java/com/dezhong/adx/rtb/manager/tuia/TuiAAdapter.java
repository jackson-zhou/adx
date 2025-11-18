package com.dezhong.adx.rtb.manager.tuia;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.App;
import com.dezhong.adx.rtb.bean.bid.Banner;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Creative;
import com.dezhong.adx.rtb.bean.bid.Device;
import com.dezhong.adx.rtb.bean.bid.Geo;
import com.dezhong.adx.rtb.bean.bid.Imp;
import com.dezhong.adx.rtb.bean.bid.Track;
import com.dezhong.adx.rtb.bean.bid.User;
import com.dezhong.adx.rtb.bean.bid.Video;
import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.tuia.enums.TuiADevicetypeEnum;
import com.dezhong.adx.rtb.manager.tuia.enums.TuiAMacroEnum;
import com.dezhong.adx.rtb.manager.tuia.enums.TuiAOrientationEnum;
import com.dezhong.adx.rtb.manager.tuia.enums.TuiAOsTypeEnum;
import com.dezhong.adx.rtb.manager.tuia.enums.TuiATypeEnum;
import com.dezhong.adx.rtb.manager.tuia.req.TuiAReq;
import com.dezhong.adx.rtb.manager.tuia.req.bean.TuiAAppReqBean;
import com.dezhong.adx.rtb.manager.tuia.req.bean.TuiAAssetsReqBean;
import com.dezhong.adx.rtb.manager.tuia.req.bean.TuiABannerReqBean;
import com.dezhong.adx.rtb.manager.tuia.req.bean.TuiADeviceReqBean;
import com.dezhong.adx.rtb.manager.tuia.req.bean.TuiAGeoReqBean;
import com.dezhong.adx.rtb.manager.tuia.req.bean.TuiAImpReqBean;
import com.dezhong.adx.rtb.manager.tuia.req.bean.TuiANativeadReqBean;
import com.dezhong.adx.rtb.manager.tuia.req.bean.TuiAUserReqBean;
import com.dezhong.adx.rtb.manager.tuia.req.bean.TuiAVideoReqBean;
import com.dezhong.adx.rtb.manager.tuia.res.TuiARes;
import com.dezhong.adx.rtb.manager.tuia.res.bean.TuiABidAdImgResBean;
import com.dezhong.adx.rtb.manager.tuia.res.bean.TuiABidAdVideoResBean;
import com.dezhong.adx.rtb.manager.tuia.res.bean.TuiABidResBean;
import io.netty.util.internal.StringUtil;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Component
public class TuiAAdapter extends BasicParamAdapter<TuiAReq, TuiARes> {

    public TuiAAdapter() {
        mappingResult = TuiAMacroEnum.mappingResult();
    }

    @Override
    public TuiAReq getRequest(BidRequest bidRequest, Slot slot) {

        Integer tuiASlotType = TuiATypeEnum.match(slot.getSlotTypeId());
        String dspSlotCode = slot.getDspSlotCode();

        TuiAReq tuiAReq = TuiAReq.builder()
                .id(getBidId())
                .imp(buildImp(tuiASlotType, dspSlotCode, bidRequest.getImp()))
                .app(buildApp(bidRequest.getApp()))
                .device(buildDevice(bidRequest.getDevice()))
                .user(buildUser(bidRequest.getUser()))
                //.ext(TuiAExtReqBean.builder().atype(4).build())
                .build();

        List<Imp> impList = bidRequest.getImp();
        Imp imp = impList.get(0);
        tuiAReq.setTagid(imp.getTagid());
        tuiAReq.setImpid(imp.getId());
        tuiAReq.setBidfloor(imp.getBidfloor());
        tuiAReq.setRofit(imp.getRofit());

        return tuiAReq;
    }

    @Override
    public BidResponse getResponse(TuiAReq req, TuiARes res, BidRequest bidRequest, Slot slot) {
        TuiABidResBean tuiABidResBean = CollectionUtils.isEmpty(res.getSeatbid())?null:res.getSeatbid().get(0).getBid().get(0);

        Creative creative = Creative.builder()
                .deeplink(tuiABidResBean.getDeep_link())
                .clickUrl(tuiABidResBean.getDurl())
                .build();

        String adJsonStr = tuiABidResBean.getAdm();
        Integer adType = tuiABidResBean.getAd_type();
        //1:图片
        if (Objects.equals(adType,1) && !StringUtil.isNullOrEmpty(adJsonStr)){
            TuiABidAdImgResBean ad = JSON.parseObject(adJsonStr, TuiABidAdImgResBean.class);
            creative.setImgUrl(ad.getImgurl())
                    .setTitle(ad.getTitle())
                    .setTextDesc(ad.getContent())
            ;
        }
        //2:视频
        if (Objects.equals(adType,2) && !StringUtil.isNullOrEmpty(adJsonStr)){
            TuiABidAdVideoResBean ad = JSON.parseObject(adJsonStr, TuiABidAdVideoResBean.class);
            creative.setImgUrl(ad.imgUrl())
                    .setVideoUrl(ad.getVideourl())
                    .setDuration(StringUtil.isNullOrEmpty(ad.getVideoduration())?null:Integer.parseInt(ad.getVideoduration()))
                    .setTitle(ad.getTitle())
                    .setLogoUrl(ad.getIcon())
            ;
        }

        List<Track> tracking = new ArrayList<>();
        tracking.add(macroSubstitution(EventTypeEnum.IMP, tuiABidResBean.getNurl(),TuiAMacroEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, tuiABidResBean.getCurl(),TuiAMacroEnum.mappingResult()));

        if (!StringUtil.isNullOrEmpty(tuiABidResBean.getDeep_link())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, tuiABidResBean.getDpsucc(),TuiAMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, tuiABidResBean.getDpfail(),TuiAMacroEnum.mappingResult()));
        }

        if(CollectionUtils.isEmpty(tuiABidResBean.getDn_start())){
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, tuiABidResBean.getDn_start(),TuiAMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, tuiABidResBean.getDn_succ(),TuiAMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, tuiABidResBean.getDn_inst_start(),TuiAMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, tuiABidResBean.getDn_inst_succ(),TuiAMacroEnum.mappingResult()));
        }

        return BidResponse.builder()
                .tagid(req.getTagid())
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(req.getImpid())
                .slot(slot)
                .crid(tuiABidResBean.getCid())
                .creative(creative)
                .tracking(tracking)
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
//                .basePrice(tuiABidResBean.getPrice())
                .build();
    }


    private TuiABannerReqBean buildBanner(Integer type, Banner banner) {
        if (TuiATypeEnum.isBanner(type) && Objects.nonNull(banner)) {
            return TuiABannerReqBean.builder()
                    .mimes(banner.getMimes())
                    .w(banner.getW())
                    .h(banner.getH())
                    .build();
        }
        return null;
    }

    private TuiANativeadReqBean buildNativead(Integer type) {
        if (TuiATypeEnum.isNativead(type)) {
            // 1-1(一图一文),1-2(图文摘要)
            List<TuiAAssetsReqBean> assets = new ArrayList<>();
            assets.add(TuiAAssetsReqBean.builder().id("1-1").w(1280).h(720).build());
            assets.add(TuiAAssetsReqBean.builder().id("1-2").w(1280).h(720).build());
            return TuiANativeadReqBean.builder()
                    .template_ids(Arrays.asList("1-1", "1-2"))
                    .assets(assets)
                    .build();
        }
        return null;
    }

    private TuiAVideoReqBean buildVideo(Integer type, Video video) {
        if (TuiATypeEnum.isVideo(type) && Objects.nonNull(video)) {
            return TuiAVideoReqBean.builder()
                    .mimes(video.getMimes())
                    .minduration(video.getMinduration())
                    .maxduration(video.getMaxduration())
                    .w(video.getW())
                    .h(video.getH())
                    .build();
        }
        return null;
    }

    private List<TuiAImpReqBean> buildImp(Integer type, String slotCode, List<Imp> requestImpList) {
        List<TuiAImpReqBean> impList = new ArrayList<>();
        requestImpList.forEach(reqImp -> {
            impList.add(TuiAImpReqBean.builder()
                    .id(reqImp.getId())
                    .type(type)
                    .pid(slotCode)
                    .banner(buildBanner(type, reqImp.getBanner()))
                    .nativead(buildNativead(type))
                    .video(buildVideo(type, reqImp.getVideo()))
                    .bidtype(0)
                    .bidfloor(0)
                    .support_dp(1)
                    .support_down(1)
                    .support_wx(2)
                    .build());
        });
        return impList;
    }

    private TuiAAppReqBean buildApp(App app) {
        return TuiAAppReqBean.builder()
                .id(app.getId())
                .name(app.getName())
                .bundle(app.getBundle())
                .ver(app.getVer())
                .keywords(StringUtil.isNullOrEmpty(app.getKeywords()) ? null : Arrays.asList(app.getKeywords().split(",")))
                .build();
    }

    private TuiADeviceReqBean buildDevice(Device reqDevice) {
        TuiADeviceReqBean device = TuiADeviceReqBean.builder()
                .ip(reqDevice.getIp())
                .ua(reqDevice.getUa())
                .carrier(getCarrier(reqDevice.getCarrier()))
                .connectiontype(reqDevice.getConnectiontype().getIndex())
                .devicetype(TuiADevicetypeEnum.match(reqDevice.getDevicetype()))
                .imsi(reqDevice.getImsi())
                .androidid(reqDevice.getDpid())
                .imei(reqDevice.getDid())
                .imei_md5(reqDevice.getDidmd5())
                .oaid(reqDevice.getOaid())
                .oaid_md5(reqDevice.getOaidmd5())
                .mac(reqDevice.getMac())
                .idfa(reqDevice.getIdfa())
                .idfa_md5(reqDevice.getIdfamd5())
                .uuid(reqDevice.getUserId())
                .make(reqDevice.getMake())
                .model(reqDevice.getModel())
                .appstore_ver(reqDevice.getAppstore_ver())
                .hmscore(reqDevice.getHmscore())
                .boot_mark(reqDevice.getBootmark())
                .update_mark(reqDevice.getUpdatemark())
                .lan("zh-CH")
                .os(TuiAOsTypeEnum.match(reqDevice.getOs()))
                .osv(reqDevice.getOsv())
                .osv(reqDevice.getOsv())
                .h(reqDevice.getH().toString())
                .w(reqDevice.getH().toString())
                .ppi(Objects.nonNull(reqDevice.getPpi()) ? reqDevice.getPpi().toString() : null)
                .orientation(TuiAOrientationEnum.match(reqDevice.getOrientation()))
                .build();
        if (Objects.nonNull(reqDevice.getGeo())) {
            Geo reqGeo = reqDevice.getGeo();
            device.setGeo(TuiAGeoReqBean.builder()
                    .lat(reqGeo.getLat())
                    .lon(reqGeo.getLon())
                    .build());
        }

        return device;
    }

    private TuiAUserReqBean buildUser(User reqUser) {
        if (Objects.isNull(reqUser)) {
            return null;
        }
        return TuiAUserReqBean.builder()
                .yob(reqUser.getYob())
                .gender(getUender(reqUser.getGender()))
                .keywords(StringUtil.isNullOrEmpty(reqUser.getKeywords()) ? null : Arrays.asList(reqUser.getKeywords().split(",")))
                .build();
    }

    private String getCarrier(CarrierTypeEnum carrier) {
        if (Objects.equals(carrier.getIndex(), 0)) {
            return "-1";
        }
        return carrier.getIndex().toString();
    }

    private String getUender(String gender) {
        if (Objects.equals(gender, "0")) {
            return "U";
        }
        return gender;
    }
}
