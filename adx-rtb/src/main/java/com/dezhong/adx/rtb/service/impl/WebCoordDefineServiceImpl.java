package com.dezhong.adx.rtb.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.dao.entity.WebCoorDefineRtb;
import com.dezhong.adx.rtb.dao.entity.WebCoordDefine;
import com.dezhong.adx.rtb.dao.mapper.WebCoordDefineMapper;
import com.dezhong.adx.rtb.service.WebCoordDefineService;
import com.xxl.job.core.context.XxlJobHelper;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author Szl
 */
@Service
public class WebCoordDefineServiceImpl extends ServiceImpl<WebCoordDefineMapper, WebCoordDefine> implements WebCoordDefineService {

    @Resource
    private StringRedisTemplate redis;
    @Resource
    private WebCoordDefineService webCoordDefineService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void getMacroSubstitution() {
        List<String> jsons = redis.opsForList().range(RedisConstants.MACRO_SUBSTITUTION, 0, 1000);
        XxlJobHelper.log("from redis get [r:ms:msInfo] jsons size:{}",Objects.nonNull(jsons)?jsons.size():0);
        List<WebCoordDefine> coordDefines = new ArrayList<>();
        if (Objects.nonNull(jsons) && CollectionUtil.isNotEmpty(jsons)) {
            jsons.forEach(json -> {
                WebCoorDefineRtb webCoordDefineRtb = JSON.parseObject(json, WebCoorDefineRtb.class);
                coordDefines.add(WebCoordDefine.builder()
                        .timeHour(Integer.valueOf(webCoordDefineRtb.getTimeHour()))
                        .channelId(webCoordDefineRtb.getChannelId())
                        .dspId(webCoordDefineRtb.getDspId())
                        .dspSlotId(webCoordDefineRtb.getDspSlotId())
                        .slotId(webCoordDefineRtb.getSlotId())
                        .mark(webCoordDefineRtb.getMark())
                        .uniClkSmt(webCoordDefineRtb.getUniClkSmt())
                        .sw(webCoordDefineRtb.getSw())
                        .sh(webCoordDefineRtb.getSh())
                        .downX(webCoordDefineRtb.getDownX())
                        .downY(webCoordDefineRtb.getDownY())
                        .upX(webCoordDefineRtb.getUpX())
                        .upY(webCoordDefineRtb.getUpY())
                        .ts(webCoordDefineRtb.getTs())
                        .tss(webCoordDefineRtb.getTss())
                        .build());
            });
            webCoordDefineService.saveBatch(coordDefines);
            XxlJobHelper.log("save data size:{}",coordDefines.size());
            redis.opsForList().trim(RedisConstants.MACRO_SUBSTITUTION, jsons.size(), -1);
        }
    }
}
