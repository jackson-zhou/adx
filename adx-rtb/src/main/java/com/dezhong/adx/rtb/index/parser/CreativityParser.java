package com.dezhong.adx.rtb.index.parser;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.dezhong.adx.rtb.dao.entity.AdCreativity;
import com.dezhong.adx.rtb.dao.mapper.CreativityMapper;
import com.dezhong.adx.rtb.index.Parser;
import com.dezhong.adx.rtb.index.impl.CreativityIndex;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Szl
 * @date 2022/6/13 18:26
 */
@Slf4j
@Component
@DependsOn("systemMemory")
public class CreativityParser extends Parser {
    @Resource
    private CreativityMapper creativityMapper;
    @Resource
    private CreativityIndex creativityIndex;
    @Value("${domain.static}")
    private String domainStatic;


    @Override
    public void initParser() {
        log.info("initCreativity start");
        creativityIndex.clear();
        //只查询正常的 创意信息
        List<AdCreativity> adCreativityList = creativityMapper.selectList(new QueryWrapper<AdCreativity>().eq("idea_status", 1));
        if (CollectionUtil.isNotEmpty(adCreativityList)) {
            adCreativityList.forEach(adCreativity -> {
                if (StringUtils.hasText(adCreativity.getImgUrl())) {
                   List<String> urls  = new ArrayList<>();
                    for (String s : adCreativity.getImgUrl().split(",")) {
                        urls.add(domainStatic + s);
                    }
                    adCreativity.setImgUrlList(urls);
                }
                creativityIndex.add(adCreativity.getTaskId() + "_" + adCreativity.getDspSlotId(), adCreativity);
            });
        }
        log.info("initCreativity end");
    }
}
