package com.dezhong.adx.admin.controller.module;

import com.dezhong.adx.admin.controller.bean.req.account.LoginReq;
import com.dezhong.adx.admin.controller.bean.req.account.UpdatePasswordReq;
import com.dezhong.adx.admin.controller.bean.req.report.AddBillUrlReq;
import com.dezhong.adx.admin.controller.bean.res.account.RouterRes;
import com.dezhong.adx.admin.controller.bean.res.user.UserRes;
import com.dezhong.adx.admin.service.wrapper.account.AuthService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 账号表 表控制层
 *
 * @author cjf
 * @since 2021-04-18 21:23:40
 */
@RestController
@Api(value = "登录验证", tags = "登录验证")
public class AuthController {

    @Resource
    private AuthService authService;

    @PostMapping("login")
    @ApiOperation(value = "登录")
    public R<UserRes> login(@RequestBody LoginReq loginReq) {
        return R.ok(authService.login(loginReq.getUsername(), loginReq.getPassword()));
    }

    @GetMapping("getRouters")
    @ApiOperation(value = "获取路由信息")
    public R<List<RouterRes>> getRouters() {
        return R.ok(authService.getRouters());
    }

    @PutMapping(value = "/update/password")
    @ApiOperation(value = "修改密码", httpMethod = "PUT")
    public R<Object> updatePassword(@RequestBody UpdatePasswordReq req) {
        authService.updatePassword(req);
        return R.ok();
    }

}
