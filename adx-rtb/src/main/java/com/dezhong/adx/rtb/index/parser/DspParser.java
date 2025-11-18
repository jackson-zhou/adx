package com.dezhong.adx.rtb.index.parser;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.dao.entity.UserDsp;
import com.dezhong.adx.rtb.dao.mapper.UserDspMapper;
import com.dezhong.adx.rtb.index.Parser;
import com.dezhong.adx.rtb.index.impl.DspIndex;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by cjf on 2021/08/18.
 */
@Slf4j
@Component
@DependsOn("systemMemory")
public class DspParser extends Parser {
    @Resource
    private DspIndex dspIndex;
    @Resource
    private UserDspMapper userDspMapper;


    @Override
    public void initParser() {
        log.info("initDsp start");
        dspIndex.clear();
        List<UserDsp> channels = userDspMapper.selectList(null);
        if (CollectionUtil.isNotEmpty(channels)) {
            channels.forEach(dsp -> dspIndex.add(dsp.getDspId(), dsp));
        }
        log.info("initDsp end");
    }
}
