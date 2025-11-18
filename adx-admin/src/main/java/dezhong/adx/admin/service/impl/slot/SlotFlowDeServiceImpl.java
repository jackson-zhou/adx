package com.dezhong.adx.admin.service.impl.slot;

import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.slot.DeleteSlotFlowInfosReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.dao.entity.SlotFlow;
import com.dezhong.adx.admin.dao.mapper.SlotFlowMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.slot.SlotFlowDeService;
import com.dezhong.adx.admin.service.wrapper.slot.TopService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.ServletUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;

/**
 * Created by Szl on 2021/10/14 11:39
 */
@Slf4j
@Service
public class SlotFlowDeServiceImpl implements SlotFlowDeService {
    @Resource
    private SlotFlowMapper slotFlowMapper;

    @Resource
    private StringRedisTemplate redis;

    @Resource
    private TokenService tokenService;

    @Resource
    private TopService topService;

    @Override
    public void deleteSlotFlowInfo(DeleteSlotFlowInfosReq deleteSlotFlowInfosReq) {
        try {
            LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
            log.info("{}执行了，流量配置编号：{}的{}。", loginRes.getUser().getAccountName(), deleteSlotFlowInfosReq.getFlowId(), deleteSlotFlowInfosReq.getState() == 0 ? "启动" : "停止");
            SlotFlow slotFlow = SlotFlow.builder()
                    .flowId(deleteSlotFlowInfosReq.getFlowId())
                    .deliveryStatus(deleteSlotFlowInfosReq.getState())
                    .handlers(loginRes.getUser().getAccountName())
                    .build();
            slotFlowMapper.updateById(slotFlow);
            redis.convertAndSend(RedisConstants.DATA_UPDATE, deleteSlotFlowInfosReq.getSlotId().toString());
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DELETE_SLOT_FLOW_INFO, e);
        }

    }
}
