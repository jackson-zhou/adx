package com.dezhong.adx.rtb.index.parser;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.index.DspDauConfig;
import com.dezhong.adx.rtb.index.Parser;
import com.dezhong.adx.rtb.index.impl.DauConfigIndex;
import com.dezhong.adx.rtb.service.DauConfigService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by wenfang.shen on 2022/12/5
 */
@Slf4j
@Component
@DependsOn("systemMemory")
public class DauConfigParser extends Parser {
    @Resource
    private DauConfigIndex dauConfigIndex;

    @Resource
    private DauConfigService dauConfigService;

    @Override
    public void initParser() {
        log.info("init dauConfig start");
        dauConfigIndex.clear();
        List<DspDauConfig> dspDauConfigs = dauConfigService.selectDauConfig();
        if (CollectionUtil.isNotEmpty(dspDauConfigs)) {
            dspDauConfigs.forEach(dsp -> {
                dauConfigIndex.add(dsp.getDspSlotId(), dsp);
            });
        }
        dauConfigService.calcProportionDau();
        // 计算小时DAU
        dauConfigService.calcHourDau();
        log.info("intt dauConfig end");
    }
}
