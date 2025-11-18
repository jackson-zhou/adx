package com.dezhong.adx.rtb.index.parser;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.dezhong.adx.rtb.dao.entity.WebSlotInfo;
import com.dezhong.adx.rtb.dao.mapper.WebSlotInfoMapper;
import com.dezhong.adx.rtb.index.Parser;
import com.dezhong.adx.rtb.index.impl.ChannelMapIndex;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author zby  2022/6/7 11:20
 */
@Slf4j
@Component
@DependsOn("systemMemory")
public class ChannelMapParser extends Parser {

    @Resource
    private ChannelMapIndex channelMapIndex;

    @Resource
    private WebSlotInfoMapper webSlotInfoMapper;

    @Override
    public void initParser() {
        log.info("initChannelMap start");
        channelMapIndex.clear();
        QueryWrapper<WebSlotInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.isNotNull("map_slot_id");
        List<WebSlotInfo> webSlotInfos = webSlotInfoMapper.selectList(queryWrapper);
        if (CollectionUtil.isNotEmpty(webSlotInfos)) {
            for (WebSlotInfo webSlotInfo : webSlotInfos) {
                channelMapIndex.add(webSlotInfo.getMapSlotId(), webSlotInfo.getSlotId());
                channelMapIndex.addSlotInfoExt(webSlotInfo);
            }
        }
        log.info("initChannelMap end");
    }
}
