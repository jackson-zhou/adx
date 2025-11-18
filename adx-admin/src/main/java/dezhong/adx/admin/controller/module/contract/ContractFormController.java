package com.dezhong.adx.admin.controller.module.contract;



import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.contract.AddContractReq;
import com.dezhong.adx.admin.controller.bean.req.contract.GetContractReq;
import com.dezhong.adx.admin.controller.bean.req.contract.PutContractReq;
import com.dezhong.adx.admin.controller.bean.req.slot.AddCreativeReq;
import com.dezhong.adx.admin.controller.bean.res.contract.ContractRes;
import com.dezhong.adx.admin.service.wrapper.contract.ContractFormService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.log4j.Log4j;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import java.util.List;


/**
 * 合同表(ContractForm)表控制层
 *
 * @author Szl
 * @since 2022-08-19 11:15:12
 */
@RestController
@RequestMapping("contractForm")
@Api(value = "合同模板", tags = "合同模板")
@Log4j
public class ContractFormController {
    /**
     * 服务对象
     */
    @Resource
    private ContractFormService contractFormService;

    @PostMapping(value = "/add/contract")
    @ApiOperation(value = "添加合同模板", httpMethod = "POST")
    public R<Object> addContract(@RequestBody AddContractReq req){
        contractFormService.addContract(req);
        return R.ok();
    }

    @PutMapping(value = "/put/contract")
    @ApiOperation(value = "修改合同模板", httpMethod = "PUT")
    public R<Object> putContract(@RequestBody PutContractReq req){
        contractFormService.putContract(req);
        return R.ok();
    }

    @GetMapping(value = "/get/contract")
    @ApiOperation(value = "获取合同模板表", httpMethod = "GET")
    public R<Page<ContractRes>> getGetContract(GetContractReq req){
        return R.ok(contractFormService.getGetContract(req));
    }

    @DeleteMapping(value = "/get/contract")
    @ApiOperation(value = "删除合同模板数据", httpMethod = "DELETE")
    public R<Object> deleteContract(Integer deleteId){
        contractFormService.deleteContract(deleteId);
        return R.ok();
    }
}

