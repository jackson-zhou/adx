package com.dezhong.adx.rtb.manager;


import com.alibaba.csp.sentinel.slots.block.RuleConstant;
import com.alibaba.csp.sentinel.slots.block.degrade.DegradeRule;
import com.alibaba.fastjson.JSONObject;
import com.dezhong.adx.rtb.bean.FeedbackReq;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.req.RequestGeneratorReq;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * 提供给其他业务组件访问DSP API的统一接口
 *
 * @author by cjf on 2021/4/5.
 */
public abstract class RequestService {
    protected final Logger log = LoggerFactory.getLogger(getClass());
    protected final Logger fblog = LoggerFactory.getLogger("fb");
    protected final Logger elog = LoggerFactory.getLogger("error");

    public static List<DegradeRule> degradeRuleList = new ArrayList<>();

    public abstract List<BidResponse> bidding(BidRequest bidRequest, Slot slot);

    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {
        return null;
    };


    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        return null;
    }

    public void lossReport(BidResponse bidResponse, Slot slot){};


    public RequestService() {

        // 异常数熔断规则
//        DegradeRule errorDegrade = new DegradeRule();
//        errorDegrade.setResource(this.getClass().getSimpleName());
//        errorDegrade.setGrade(RuleConstant.DEGRADE_GRADE_EXCEPTION_COUNT);
//        errorDegrade.setCount(1);  // 异常数
//        errorDegrade.setTimeWindow(120); // 限制时长
//        errorDegrade.setMinRequestAmount(1); // 触发条件的最小请求数
//        errorDegrade.setStatIntervalMs(5000); // 条件判断时长，也就是对多长时间的数据进行统计判断。
//        degradeRuleList.add(errorDegrade);

        // 慢调用熔断规则
        DegradeRule slowCall = new DegradeRule();
        slowCall.setResource(this.getClass().getSimpleName());
        slowCall.setGrade(RuleConstant.DEGRADE_GRADE_RT);
        slowCall.setCount(1000); // 最大耗时
        slowCall.setSlowRatioThreshold(0.6); // 慢速比例阈值。  0.0 --- 1
        slowCall.setTimeWindow(60); // 限制时长
        slowCall.setMinRequestAmount(200); // 触发条件的最小请求数
        slowCall.setStatIntervalMs(5000); // 条件判断时长，也就是对多长时间的数据进行统计判断。
        degradeRuleList.add(slowCall);

    }

    public void feedback(FeedbackReq req){};


}
