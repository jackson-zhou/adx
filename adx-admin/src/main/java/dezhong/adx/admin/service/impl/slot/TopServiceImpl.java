package com.dezhong.adx.admin.service.impl.slot;

import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.slot.SlotFlowTopReq;
import com.dezhong.adx.admin.controller.bean.req.slot.SlotOneManageReq;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotOneManageRes;
import com.dezhong.adx.admin.dao.entity.SlotFlow;
import com.dezhong.adx.admin.dao.mapper.SlotFlowMapper;
import com.dezhong.adx.admin.service.wrapper.slot.SlotFlowService;
import com.dezhong.adx.admin.service.wrapper.slot.TopService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import jakarta.annotation.Resource;
import jakarta.mail.internet.MimeMessage;
import java.util.HashMap;
import java.util.Map;

/**
 * Created by Szl on 2021/10/14 13:29
 */
@Slf4j
@Service
public class TopServiceImpl implements TopService {

    @Resource
    private SlotFlowMapper slotFlowMapper;


    @Override
    public void slotFlowTop(SlotFlowTopReq slotFlowTopReq) {
        try {
            SlotFlow slotFlow = SlotFlow.builder()
                    .sort(slotFlowTopReq.getSort())
                    .flowId(slotFlowTopReq.getFlowId())
                    .build();

            slotFlowMapper.updateById(slotFlow);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.SLOT_FLOW_TOP, e);
        }
    }
}
