package com.dezhong.adx.admin.controller.module.account.permission;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.account.permission.AddAccountReq;
import com.dezhong.adx.admin.controller.bean.req.account.permission.ListReq;
import com.dezhong.adx.admin.controller.bean.req.account.permission.UpdateAccountReq;
import com.dezhong.adx.admin.controller.bean.req.account.permission.UpdateAccountStatusReq;

import com.dezhong.adx.admin.controller.bean.res.account.permission.AdminCountListRes;
import com.dezhong.adx.admin.service.wrapper.account.UserAccountService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.nio.charset.StandardCharsets;

/**
 * @author zby  2022/11/1 19:09
 */
@RestController
@RequestMapping("/admin")
public class AdminAdministrationController {

    @Resource
    private UserAccountService userAccountService;


    @GetMapping(value = "/list")
    @ApiOperation(value = "管理员管理列表", httpMethod = "GET")
    public R<Page<AdminCountListRes>> list(ListReq req) {
        return R.ok(userAccountService.getAdminList(req));
    }




    @PostMapping(value = "/add")
    @ApiOperation(value = "添加账号信息", httpMethod = "POST")
    public R<Object> addAccountInfo(@RequestBody AddAccountReq req){
        try {
            userAccountService.addAccountInfo(req);
            return R.ok();
        } catch (Exception e) {
            return R.failed("-1",e.getMessage());
        }
    }



    @PutMapping(value = "/update")
    @ApiOperation(value = "修改账号信息", httpMethod = "PUT")
    public R<Object> updateAccount(@RequestBody UpdateAccountReq req) {
        userAccountService.updateAccount(req);
        return R.ok();
    }

    @PutMapping(value = "/update/status")
    @ApiOperation(value = "修改账号状态", httpMethod = "PUT")
    public R<Object> updateStatus(@RequestBody UpdateAccountStatusReq req) {
        userAccountService.updateStatus(req);
        return R.ok();
    }



}
