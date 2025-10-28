package com.dezhong.adx.admin.service.wrapper.contract;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.contract.AddContractReq;
import com.dezhong.adx.admin.controller.bean.req.contract.GetContractReq;
import com.dezhong.adx.admin.controller.bean.req.contract.PutContractReq;
import com.dezhong.adx.admin.controller.bean.res.contract.ContractRes;
import com.dezhong.adx.admin.dao.entity.ContractForm;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 合同表(ContractForm)表服务接口
 *
 * @author Szl
 * @since 2022-08-19 11:15:12
 */
public interface ContractFormService extends IService<ContractForm> {
    void addContract(AddContractReq req);

    void putContract(PutContractReq req);

    Page<ContractRes> getGetContract(GetContractReq req);

    void expirationWarning() throws Exception;

    void deleteContract(Integer deleteId);
}

