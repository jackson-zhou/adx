package com.dezhong.adx.rtb.index.parser;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dezhong.adx.rtb.dao.entity.DspLink;
import com.dezhong.adx.rtb.dao.mapper.DspLinkMapper;
import com.dezhong.adx.rtb.index.Parser;
import com.dezhong.adx.rtb.index.impl.DspLinkIndex;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by cjf on 2024/05/11.
 */
@Slf4j
@Component
@DependsOn("systemMemory")
public class DspLinkParser extends Parser {

    @Resource
    private DspLinkMapper dspLinkMapper;
    @Resource
    private DspLinkIndex dspLinkIndex;


    @Override
    public void initParser() {
        log.info("initDspLink start");
        dspLinkIndex.clear();
        List<DspLink> dspLinks = dspLinkMapper.selectList(new LambdaQueryWrapper<DspLink>().eq(DspLink::getIsDelete, 0));
        if (CollectionUtil.isNotEmpty(dspLinks)) {
            dspLinks.forEach(link -> dspLinkIndex.add(link.getLinkId(), link));
        }
        log.info("initDspLink end");
    }
}

