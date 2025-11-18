package com.adx.rtb.api;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.bid.service.impl.BiddingServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * 统一竞价接口 Controller
 * 处理标准 OpenRTB 格式的竞价请求
 * 迁移自旧代码的 AllianceController
 */
@Slf4j
@RestController
@RequestMapping("/alliance")
@Tag(name = "竞价接口", description = "统一竞价接口")
@RequiredArgsConstructor
public class BiddingController {

    private final BiddingServiceImpl biddingService;
    private final ObjectMapper objectMapper;

    /**
     * 标准竞价接口（JSON格式）
     */
    @PostMapping("/bid")
    @Operation(summary = "竞价请求", description = "处理标准OpenRTB格式的竞价请求")
    public BiddingResponse handleBidRequest(@RequestBody FullBidRequest request, HttpServletResponse response) {
        long startTime = System.currentTimeMillis();
        boolean flagLog = shouldLog();
        
        if (flagLog) {
            try {
                log.info("alliance req:{}", objectMapper.writeValueAsString(request));
            } catch (Exception e) {
                log.warn("序列化请求失败", e);
            }
        }

        BiddingResponse biddingResponse = new BiddingResponse();
        biddingResponse.setId(request.getId());
        biddingResponse.setBidid(generateBidId());

        try {
            // 设置请求元数据
            request.setReqStartTime(startTime);
            request.setFlagLog(flagLog);
            request.setTest(1);

            // 执行竞价（使用完整版本）
            FullBidResponse bidResponse = biddingService.bidding(request);
            
            if (flagLog) {
                log.info("alliance bidding result -> hasBid:{}", bidResponse != null);
            }

            if (bidResponse == null) {
                response.setStatus(HttpStatus.NO_CONTENT.value());
                return biddingResponse;
            }

            // 构建响应
            List<BiddingResponse.SeatBid> seatBids = new ArrayList<>();
            BiddingResponse.SeatBid seatBid = new BiddingResponse.SeatBid();
            List<BiddingResponse.Bid> bids = new ArrayList<>();
            
            BiddingResponse.Bid bid = new BiddingResponse.Bid();
            bid.setId(bidResponse.getBidid());
            bid.setImpid(bidResponse.getImpid());
            bid.setPrice(bidResponse.getBidPrice());
            bid.setNurl(bidResponse.getNurl());
            if (bidResponse.getCreative() != null) {
                String creativeId = bidResponse.getCreative().getCreativeId() != null 
                    ? bidResponse.getCreative().getCreativeId().toString() : null;
                bid.setAdid(creativeId);
                bid.setCrid(creativeId);
            }
            bids.add(bid);
            
            seatBid.setBid(bids);
            seatBids.add(seatBid);
            biddingResponse.setSeatbid(seatBids);

            long endTime = System.currentTimeMillis() - startTime;
            biddingResponse.setTiming(endTime);
            
            if (endTime > 300) {
                String tagid = request.getImp() != null && !request.getImp().isEmpty() 
                    ? request.getImp().get(0).getTagid() : "unknown";
                log.info("执行 slot:{} 花费时间(单位：毫秒)：{}", tagid, endTime);
            }

            if (flagLog && !CollectionUtils.isEmpty(bids)) {
                try {
                    log.info("alliance parsed bidResponse -> slotId:{}, bidId:{}, impId:{}, creative:{}",
                        request.getImp() != null && !request.getImp().isEmpty() 
                            ? request.getImp().get(0).getTagid() : "unknown",
                        bidResponse.getBidid(),
                        bidResponse.getImpid(),
                        objectMapper.writeValueAsString(bidResponse.getCreative()));
                } catch (Exception e) {
                    log.warn("序列化响应失败", e);
                }
            }

            return biddingResponse;
        } catch (Exception e) {
            log.error("alliance bid error", e);
            response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
            return biddingResponse;
        }
    }

    /**
     * 压缩格式竞价接口（GZIP）
     */
    @PostMapping("/gzip")
    @Operation(summary = "GZIP压缩竞价请求", description = "处理GZIP压缩的标准OpenRTB格式竞价请求")
    public BiddingResponse handleGzipRequest(@RequestBody FullBidRequest request, HttpServletResponse response) {
        // GZIP解压由Spring自动处理，后续可以添加解压逻辑
        return handleBidRequest(request, response);
    }

    /**
     * 判断是否需要记录日志（10%采样）
     */
    private boolean shouldLog() {
        return Math.random() < 0.1;
    }

    /**
     * 生成竞价ID
     */
    private String generateBidId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    /**
     * 竞价响应DTO
     */
    public static class BiddingResponse {
        private String id;
        private String bidid;
        private List<SeatBid> seatbid;
        private Long timing;

        // Getters and Setters
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getBidid() { return bidid; }
        public void setBidid(String bidid) { this.bidid = bidid; }
        public List<SeatBid> getSeatbid() { return seatbid; }
        public void setSeatbid(List<SeatBid> seatbid) { this.seatbid = seatbid; }
        public Long getTiming() { return timing; }
        public void setTiming(Long timing) { this.timing = timing; }

        public static class SeatBid {
            private List<Bid> bid;

            public List<Bid> getBid() { return bid; }
            public void setBid(List<Bid> bid) { this.bid = bid; }
        }

        public static class Bid {
            private String id;
            private String impid;
            private java.math.BigDecimal price;
            private String nurl;
            private String adid;
            private String crid;

            // Getters and Setters
            public String getId() { return id; }
            public void setId(String id) { this.id = id; }
            public String getImpid() { return impid; }
            public void setImpid(String impid) { this.impid = impid; }
            public java.math.BigDecimal getPrice() { return price; }
            public void setPrice(java.math.BigDecimal price) { this.price = price; }
            public String getNurl() { return nurl; }
            public void setNurl(String nurl) { this.nurl = nurl; }
            public String getAdid() { return adid; }
            public void setAdid(String adid) { this.adid = adid; }
            public String getCrid() { return crid; }
            public void setCrid(String crid) { this.crid = crid; }
        }
    }
}

