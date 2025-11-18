package com.dezhong.adx.admin.service.impl.slot;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.controller.bean.req.slot.SlotDspNameReq;
import com.dezhong.adx.admin.controller.bean.res.slot.RouteAddressRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotDspNameRes;
import com.dezhong.adx.admin.dao.entity.SlotDsp;
import com.dezhong.adx.admin.dao.mapper.SlotDspMapper;
import com.dezhong.adx.admin.service.wrapper.slot.SlotDspService;
import com.dezhong.adx.admin.util.BeanUtil;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * DSP 广告位信息(WebSlotDsp)表服务实现类
 *
 * @author cjf
 * @since 2021-08-09 17:23:39
 */
@Service
public class SlotDspServiceImpl extends ServiceImpl<SlotDspMapper, SlotDsp> implements SlotDspService {

    @Resource
    private SlotDspMapper mapper;
    @Resource
    private StringRedisTemplate redis;

    @Override
    public List<SlotDspNameRes> getDspSlotName(SlotDspNameReq req) {
        return BeanUtil.copyList(mapper.getDspSlotName(req), SlotDspNameRes.class);
    }

    /**
     * 无条件获取 slotdsp 的name 与 编号
     *
     * @return SlotDspNameRes
     */
    @Override
    public List<SlotDspNameRes> getNotWhereDspSlotName(Integer dspId) {
        //创建条件构造器
        QueryWrapper<SlotDsp> slotDspQueryWrapper = new QueryWrapper<>();
        //根据 dsp——id 条件 未 某某
        slotDspQueryWrapper.eq("dsp_id", dspId);
        //执行查询 并且返回
        return BeanUtil.copyList(mapper.selectList(slotDspQueryWrapper), SlotDspNameRes.class);
    }

    /**
     * 根据条件查询 类型为 CPA 的 DSP广告位.
     */
    @Override
    public List<SlotDspNameRes> getCpdDspSlotName(Integer dspId) {
        return mapper.getCpdDspSlotName(dspId);
    }

    @Override
    public List<RouteAddressRes> getRouteAddress() {
        Map<Object, Object> entries = redis.opsForHash().entries(RedisConstants.ROUTE_ADDRESS);
        if (!CollectionUtils.isEmpty(entries)) {
            List<RouteAddressRes> data = new ArrayList<>(entries.size());
            entries.forEach((name, ip) -> data.add(RouteAddressRes.builder()
                    .name(name.toString()).ip(ip.toString()).build()));
            return data;
        }
        return null;
    }

    @Override
    public List<SlotDspNameRes> getDspSlotNameDimList(String name) {
        List<SlotDsp> slotDspList = mapper.selectList(new LambdaQueryWrapper<SlotDsp>()
                .like(SlotDsp::getDspSlotName,name));
        return BeanUtil.copyList(slotDspList, SlotDspNameRes.class);
    }
}
