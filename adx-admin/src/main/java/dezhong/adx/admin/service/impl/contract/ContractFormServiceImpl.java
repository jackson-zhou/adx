package com.dezhong.adx.admin.service.impl.contract;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.contract.AddContractReq;
import com.dezhong.adx.admin.controller.bean.req.contract.GetContractReq;
import com.dezhong.adx.admin.controller.bean.req.contract.PutContractReq;
import com.dezhong.adx.admin.controller.bean.res.contract.ContractRes;
import com.dezhong.adx.admin.dao.entity.ContractForm;
import com.dezhong.adx.admin.dao.mapper.ContractFormMapper;
import com.dezhong.adx.admin.service.helper.WebsiteMessageService;
import com.dezhong.adx.admin.service.wrapper.contract.ContractFormService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.BeanUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * 合同表(ContractForm)表服务实现类
 *
 * @author Szl
 * @since 2022-08-19 11:15:12
 */
@Service
public class ContractFormServiceImpl extends ServiceImpl<ContractFormMapper, ContractForm> implements ContractFormService {
    @Resource
    private ContractFormMapper contractFormMapper;
    @Resource
    private WebsiteMessageService websiteMessageService;
    @Value("${domain.static}")
    private String staticDomain;


    @Override
    public void addContract(AddContractReq req) {
        ContractForm contractForm = BeanUtil.copyProperties(req, ContractForm.class);
        contractFormMapper.insert(contractForm);
    }

    @Override
    public void putContract(PutContractReq req) {
        ContractForm contractForm = BeanUtil.copyProperties(req, ContractForm.class);
        contractFormMapper.updateById(contractForm);
    }

    @Override
    public Page<ContractRes> getGetContract(GetContractReq req) {
        Page<ContractRes> page = req.getPage(new Page<>(), "contract_id");
        List<ContractRes> contractResList = contractFormMapper.getGetContract(page, req);

        for (ContractRes contractRes : contractResList) {
            if (StringUtils.hasText(contractRes.getContractUrls())) {
                List<String> fileUrl = new ArrayList<>();
                String[] urls = contractRes.getContractUrls().split("[,，]");
                for (String url : urls) {
                    fileUrl.add(staticDomain + url);
                }
                contractRes.setContractUrl(fileUrl);
            }
        }
        return page.setRecords(contractResList);
    }

    @Override
    public void expirationWarning() {
        try {
            if (CollectionUtil.isNotEmpty(contractFormMapper.selectList(new QueryWrapper<ContractForm>().ge("effective_date", LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.DAYS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD))).le("expiration_date", LocalDateTimeUtil.offset(LocalDateTime.now(), 3, ChronoUnit.DAYS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD)))))) {
                websiteMessageService.sendEmail("<div style=\"text-align: center;\"><font color=\"#ff0000\" size=\"5\">三日内将有合同即将到期请注意！！！</font></div>", 7);
            }
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.EXPIRATION_WARNING, e);
        }
    }

    @Override
    public void deleteContract(Integer deleteId) {
        contractFormMapper.deleteById(deleteId);
    }

    public static void main(String[] args) {
        System.out.println(LocalDateTimeUtil.offset(LocalDateTime.now(), 3, ChronoUnit.DAYS)
                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD)));
    }
}

