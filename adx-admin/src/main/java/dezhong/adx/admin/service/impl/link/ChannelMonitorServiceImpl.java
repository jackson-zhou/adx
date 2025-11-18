package com.dezhong.adx.admin.service.impl.link;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.Constants;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.link.AddMonitorReq;
import com.dezhong.adx.admin.controller.bean.req.link.GetMonitorInfoReq;
import com.dezhong.adx.admin.controller.bean.req.link.UpdateMonitorReq;
import com.dezhong.adx.admin.controller.bean.res.link.GetMonitorNameRes;
import com.dezhong.adx.admin.controller.bean.res.link.GetMonitorRes;
import com.dezhong.adx.admin.dao.entity.ChannelMonitor;
import com.dezhong.adx.admin.dao.entity.UserChannel;
import com.dezhong.adx.admin.dao.mapper.ChannelMonitorMapper;
import com.dezhong.adx.admin.dao.mapper.UserChannelMapper;
import com.dezhong.adx.admin.service.wrapper.link.ChannelMonitorService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.BeanUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by cjf on 2024/04/22.
 */
@Slf4j
@Service
public class ChannelMonitorServiceImpl extends ServiceImpl<ChannelMonitorMapper, ChannelMonitor> implements ChannelMonitorService {

    @Resource
    private UserChannelMapper userChannelMapper;
    @Resource
    private StringRedisTemplate redis;

    @Value("${domain.rtb}")
    private String rtbDomain;

    @Override
    public void addMonitor(AddMonitorReq addMonitorReq) {
        try {
            log.info("addMonitor req:{}", JSON.toJSONString(addMonitorReq));
            UserChannel userChannel = userChannelMapper.selectById(addMonitorReq.getChannelId());
            if (userChannel == null) {
                throw new ServiceException(SystemErrorEnum.ADD_CHANNEL_MONITOR);
            }
            ChannelMonitor channelMonitor = BeanUtil.copyProperties(addMonitorReq, ChannelMonitor.class);
            save(channelMonitor);

            StringBuilder splicing = new StringBuilder();
            splicing.append("&chid=").append(addMonitorReq.getChannelId());
            splicing.append("&mid=").append(channelMonitor.getMonitorId());
            splicing.append("&dspid=").append(addMonitorReq.getDspId());
            splicing.append("&linkid=").append(addMonitorReq.getLinkId());
            String showUrl = rtbDomain + userChannel.getUri() + userChannel.getMacroParams() + "&event=IMP" + splicing;
            String clkUrl = rtbDomain + userChannel.getUri() + userChannel.getMacroParams() + "&event=CLICK" + splicing;
            channelMonitor.setClkUrl(clkUrl);
            channelMonitor.setShowUrl(showUrl);
            updateById(channelMonitor);
            redis.opsForValue().setIfAbsent(RedisConstants.DATA_REFRESH, RedisConstants.DATA_REFRESH);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.ADD_CHANNEL_MONITOR, e);
        }
    }

    @Override
    public void updateMonitor(UpdateMonitorReq updateMonitorReq) {
        try {
            log.info("updateMonitor req:{}", JSON.toJSONString(updateMonitorReq));
            UserChannel userChannel = userChannelMapper.selectById(updateMonitorReq.getChannelId());
            if (userChannel == null) {
                throw new ServiceException(SystemErrorEnum.UPDATE_CHANNEL_MONITOR);
            }
            ChannelMonitor channelMonitor = BeanUtil.copyProperties(updateMonitorReq, ChannelMonitor.class);
            StringBuilder splicing = new StringBuilder();
            splicing.append("&chid=").append(updateMonitorReq.getChannelId());
            splicing.append("&mid=").append(channelMonitor.getMonitorId());
            splicing.append("&dspid=").append(updateMonitorReq.getDspId());
            splicing.append("&linkid=").append(updateMonitorReq.getLinkId());
            String showUrl = rtbDomain + userChannel.getUri() + userChannel.getMacroParams() + "&event=IMP" + splicing;
            String clkUrl = rtbDomain + userChannel.getUri() + userChannel.getMacroParams() + "&event=CLICK" + splicing;
            channelMonitor.setClkUrl(clkUrl);
            channelMonitor.setShowUrl(showUrl);
            updateById(channelMonitor);
            redis.opsForValue().setIfAbsent(RedisConstants.DATA_REFRESH, RedisConstants.DATA_REFRESH);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.UPDATE_CHANNEL_MONITOR, e);
        }
    }

    @Override
    public Page<GetMonitorRes> getMonitorList(GetMonitorInfoReq req) {
        Page<GetMonitorRes> page = req.getPage(new Page<>(), "monitor_id");
        return page.setRecords(getBaseMapper().getMonitorList(page, req));
    }

    @Override
    public List<GetMonitorNameRes> getMonitorName(Integer channelId) {
        List<ChannelMonitor> data = getBaseMapper()
                .selectList(new LambdaQueryWrapper<ChannelMonitor>()
                        .eq(channelId != null, ChannelMonitor::getChannelId, channelId)
                        .eq(ChannelMonitor::getIsDelete, Constants.NO_DELETE_STATUS)
                        .orderByDesc(ChannelMonitor::getMonitorId));
        return BeanUtil.copyList(data, GetMonitorNameRes.class);
    }

    @Override
    public void deleteMonitor(Integer monitorId) {
        log.info("deleteMonitor req:{}", monitorId);
        getBaseMapper().updateById(ChannelMonitor.builder().monitorId(monitorId)
                .isDelete(Constants.DELETE_STATUS).build());
        redis.opsForValue().setIfAbsent(RedisConstants.DATA_REFRESH, RedisConstants.DATA_REFRESH);
    }
}
