package com.dezhong.adx.rtb.controller.dongqiudi;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.BaseBidController;
import com.dezhong.adx.rtb.controller.dongqiudi.req.DongQiuDiReq;
import com.dezhong.adx.rtb.controller.dongqiudi.res.DongQiuDiRes;
import com.dezhong.adx.rtb.controller.dongqiudi.res.bean.DongQiuDiBidResBean;
import com.dezhong.adx.rtb.controller.dongqiudi.res.bean.DongQiuDiSeatBidResBean;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 懂球帝
 *
 * @author by cjf on 2021/05/26.
 */
@RestController
@RequestMapping(value = {"/dongqiudi"})
public class DongQiuDiController extends BaseBidController {

    @PostMapping(value = {"bid"})
    public DongQiuDiRes handleBidRequest(@RequestBody DongQiuDiReq req, HttpServletResponse response) {
        long startTime = System.currentTimeMillis();
        log.info("dongqiudi req:{}", JSON.toJSONString(req));
        DongQiuDiRes res = new DongQiuDiRes();
        try {
            BidRequest bidRequest = DongQiuDiBidAdapter.getBidRequest(req);
            bidRequest.setReqStartTime(startTime);

            BidResponse bidResponse = biddingService.bidding(bidRequest);
            List<DongQiuDiBidResBean> bidResBeans = new ArrayList<>();
            if (bidResponse != null) {
                String bidId = bidResponse.getBidid();
                String impId = bidResponse.getImpid();
                DongQiuDiBidResBean dongQiuDiBidResBean = DongQiuDiBidResBean.builder().id(bidId).impId(impId).build();
                DongQiuDiBidAdapter.getCreative(dongQiuDiBidResBean, req, bidRequest, bidResponse);
                dongQiuDiBidResBean.setPrice(500);
                bidResBeans.add(dongQiuDiBidResBean);
                res.setBidId(getBidId());
                res.setId(req.getId());
                res.setSeats(Collections.singletonList(DongQiuDiSeatBidResBean.builder().bids(bidResBeans).build()));
            }
            log.info("dongqiudi slot:{},res:{}", bidRequest.getImp().get(0).getTagid(), JSON.toJSONString(res));
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行 slot:{} 花费时间(单位：毫秒)：{}", bidRequest.getImp().get(0).getTagid(), endTime);
            }
            if (CollectionUtils.isEmpty(bidResBeans)) {
                response.setStatus(204);
                return null;
            }
            return res;
        } catch (Exception e) {
            elog.error("dongqiudi bid error:{}", e.getMessage(), e);
            return res;
        }
    }
}
