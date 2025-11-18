package com.dezhong.adx.admin.dao.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.contract.GetContractReq;
import com.dezhong.adx.admin.controller.bean.res.contract.ContractRes;
import org.apache.ibatis.annotations.Param;
import com.dezhong.adx.admin.dao.entity.ContractForm;

/**
 * 合同表(ContractForm)表数据库访问层
 *
 * @author Szl
 * @since 2022-08-19 11:15:12
 */
public interface ContractFormMapper extends BaseMapper<ContractForm> {
    List<ContractRes> getGetContract(@Param("page") Page<ContractRes> page, @Param("req") GetContractReq req);

}

