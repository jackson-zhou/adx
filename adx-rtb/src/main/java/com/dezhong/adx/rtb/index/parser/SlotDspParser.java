package com.dezhong.adx.rtb.index.parser;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.slots.block.RuleConstant;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRule;
import com.dezhong.adx.rtb.bean.SlotDspRule;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.dao.mapper.SlotDspMapper;
import com.dezhong.adx.rtb.index.Parser;
import com.dezhong.adx.rtb.index.impl.SlotDspIndex;
import com.dezhong.adx.rtb.support.SystemMemory;
import com.dezhong.adx.rtb.util.DateUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * @author by cjf on 2022/02/21.
 */
@Slf4j
@Component
@DependsOn("systemMemory")
public class SlotDspParser extends Parser {
    @Resource
    private SlotDspIndex slotDspIndex;
    @Resource
    private SlotDspMapper slotDspMapper;
    @Resource
    private StringRedisTemplate redis;

    @Override
    public void initParser() {
        log.info("initSlotDsp start");
        slotDspIndex.clear();
        List<SlotDspRule> slotDspList = slotDspMapper.selectAllSlotDspInfo();
        if (CollectionUtil.isNotEmpty(slotDspList)) {
            //List<FlowRule> rules = new ArrayList<>();
            //Integer serverSum = Integer.parseInt(Objects.requireNonNull(redis.opsForValue().get(RedisConstants.SERVER_QUANTITY)));
            //slotDspList.forEach(slotDsp -> {
            //    //parserSlotDspFlowLimit(slotDsp);
            //    parserSlotDspQpsLimit(slotDsp, rules, serverSum);
            //});
            //if (CollectionUtil.isNotEmpty(rules)) {
            //    FlowRuleManager.loadRules(rules);
            //}
            // 添加规则后再添加dsp广告位索引，避免索引实体存在，规则不在限制不了请求数
            slotDspList.forEach(slotDsp -> {
                slotDspIndex.add(slotDsp.getDspSlotId(), slotDsp);
                SystemMemory.loadSlotDspSwitch(slotDsp);
            });
        }
        log.info("initSlotDsp end");
    }

    /**
     * 解析广告位匀速投放
     * 废弃原因
     * (会出现突刺消耗，剩下的几分钟都是拒绝访问，当前通过QPS去做限制)
     *
     * @param slotDspRule DSP广告位信息
     */
    @Deprecated
    public void parserSlotDspFlowLimit(SlotDspRule slotDspRule) {
        if (slotDspRule.getEvenlyStatus() == 1) {
            Long flowCountTotal = redis.opsForHash().increment(RedisConstants.SLOT_DSP_TOTAL, slotDspRule.getDspSlotId().toString(), 1);

            // 每 5 分钟
            int nowTime = DateUtil.calHour(new Date());
            int result = (int) ((slotDspRule.getFlowSize() - flowCountTotal) / (24 - nowTime) / 12);
            slotDspRule.setFlowUniformSize(result);
        }
    }

    /**
     * TODO 后期在改 ，解析 DSP 广告QPS 单机均摊模式
     *
     * @param slotDspRule SlotDspRule
     * @param rules       FlowRule
     * @param serverSum   服务器数量
     */
    @Deprecated
    public void parserSlotDspQpsLimit(SlotDspRule slotDspRule, List<FlowRule> rules, Integer serverSum) {
        if (slotDspRule.getMaxQps() > 0) {
            FlowRule rule = new FlowRule();
            rule.setResource(slotDspRule.getDspSlotId().toString());
            rule.setGrade(RuleConstant.FLOW_GRADE_QPS);
            rule.setCount((double) slotDspRule.getMaxQps() / serverSum);
            rules.add(rule);
        }
    }

}
