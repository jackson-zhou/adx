package com.dezhong.adx.rtb.controller.alliance;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.BaseBidController;
import com.dezhong.adx.rtb.controller.alliance.req.AllianceBidReq;
import com.dezhong.adx.rtb.controller.alliance.res.AllianceBidRes;
import com.dezhong.adx.rtb.controller.alliance.res.bean.AllianceBidResBean;
import com.dezhong.adx.rtb.controller.alliance.res.bean.AllianceSeatBidResBean;
import org.springframework.core.convert.ConversionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 联盟接口
 *
 * @author by cjf on 2021/04/04.
 */
@RestController
@RequestMapping(value = {"/alliance"})
public class AllianceController extends BaseBidController {

    @Resource
    private ConversionService conversionService;

    @PostMapping(value = {"gzip"})
    public AllianceBidRes handleGzipRequest(@RequestBody AllianceBidReq req, HttpServletResponse response) {
        return handleBidRequest(req, response);
    }

    @PostMapping(value = {"bid"})
    public AllianceBidRes handleBidRequest(@RequestBody AllianceBidReq req, HttpServletResponse response) {
        long startTime = System.currentTimeMillis();
        boolean flagLog = true;
        if (flagLog) {
            log.info("alliance req:{}", JSON.toJSONString(req));
        }
        AllianceBidRes res = new AllianceBidRes();
        try {
            BidRequest bidRequest = conversionService.convert(req, BidRequest.class);
            bidRequest.setReqStartTime(startTime);
            bidRequest.setFlagLog(flagLog);

            BidResponse bidResponse = biddingService.bidding(bidRequest);
            if (flagLog) {
                log.info("alliance bidding result -> hasBid:{}", bidResponse != null);
            }
            List<AllianceBidResBean> bidResBeans = new ArrayList<>();
            if (bidResponse != null) {
                String bidId = bidResponse.getBidid();
                String impId = bidResponse.getImpid();
                if (flagLog) {
                    log.info("alliance parsed bidResponse -> slotId:{}, bidId:{}, impId:{}, creative:{}",
                            bidRequest.getImp().get(0).getTagid(), bidId, impId, JSON.toJSONString(bidResponse.getCreative()));
                }
                AllianceBidResBean allianceBidResBean = AllianceBidResBean.builder().id(bidId).impid(impId).build();
                AllianceBidAdapter.getCreative(allianceBidResBean, req, bidRequest, bidResponse);
                bidResBeans.add(allianceBidResBean);
                res.setBidid(getBidId());
                res.setId(req.getId());
                res.setSeatbid(Collections.singletonList(AllianceSeatBidResBean.builder().bid(bidResBeans).build()));
            }

            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行 slot:{} 花费时间(单位：毫秒)：{}", bidRequest.getImp().get(0).getTagid(), endTime);
            }
            res.setTiming(endTime);
            if (flagLog && CollectionUtil.isNotEmpty(bidResBeans)) {
                log.info("alliance slot:{},res:{}", bidRequest.getImp().get(0).getTagid(), JSON.toJSONString(res));
            }
            if (CollectionUtil.isEmpty(bidResBeans)) {
                if (flagLog) {
                    log.info("alliance slotId:{} no fill after bidding", bidRequest.getImp().get(0).getTagid());
                }
                response.setStatus(204);
                return null;
            }
            return res;
        } catch (Exception e) {
            elog.error("alliance bid error:{}", e.getMessage(), e);
            response.setStatus(500);
            res.setNbr(1);
            return res;
        }
    }
}


