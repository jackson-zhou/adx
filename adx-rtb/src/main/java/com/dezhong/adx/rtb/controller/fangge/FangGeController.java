package com.dezhong.adx.rtb.controller.fangge;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.BaseBidController;
import com.dezhong.adx.rtb.controller.fangge.req.FangGeReq;
import com.dezhong.adx.rtb.controller.fangge.res.FangGeRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 邑领
 * @author Szl
 * @date 2022/7/28 14:09
 */
@RestController
@RequestMapping("/fangge")
public class FangGeController extends BaseBidController {

    @PostMapping(value = "bid")
    public FangGeRes handleBidRequest(@RequestBody FangGeReq req, HttpServletResponse response) {
        long startTime = System.currentTimeMillis();
        boolean flagLog = ThreadLocalRandom.current().nextInt(10) == 1;

        FangGeRes res = new FangGeRes();
        try {
            if (flagLog && CollectionUtil.isNotEmpty(req.getImp())) {
                log.info("fangge slotId:{}, req:{}", req.getImp().get(0).getSlot_id(), JSON.toJSONString(req));
            }
            BidRequest bidRequest = FangGeBidAdapter.getBidRequest(req);
            bidRequest.setReqStartTime(startTime);
            bidRequest.setFlagLog(flagLog);
            BidResponse bidResponse = biddingService.bidding(bidRequest);
            log.info("fange text: {}", JSON.toJSONString(bidResponse));
            if (ObjectUtil.isEmpty(bidResponse)) {
                response.setStatus(200);
                res.setCode(0);
                res.setId(req.getId());
                res.setSeat_bid(new ArrayList<>());
                res.setMsg("请求成功，无素材填充！");
                return res;
            }
            res.setCode(0);
            res.setId(req.getId());
            res.setSeat_bid(FangGeBidAdapter.getBidRes(bidRequest, bidResponse, req, res));

            if (flagLog && CollectionUtil.isNotEmpty(req.getImp())) {
                log.info("fangge,slot:{},slotCode:{},res:{},", bidRequest.getImp().get(0).getTagid(), bidResponse.getSlot().getDspSlotCode(), JSON.toJSONString(res));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行 fangge slot:{} 花费时间(单位：毫秒)：{}", bidRequest.getImp().get(0).getTagid(), endTime);
            }
            return res;
        } catch (Exception e) {
            elog.error("fangge bid error:{}", e.getMessage(), e);
            response.setStatus(500);
            res.setCode(500);
            res.setId(req.getId());
            res.setMsg("服务器异常！");
            return res;
        }
    }
}
