package com.dezhong.adx.admin.service.wrapper.account;

import com.dezhong.adx.admin.controller.bean.req.account.UpdatePasswordReq;
import com.dezhong.adx.admin.controller.bean.res.account.RouterRes;
import com.dezhong.adx.admin.controller.bean.res.user.UserRes;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author by cjf on 2021/06/21.
 */
public interface AuthService {
    UserRes login(String username, String password);

    List<RouterRes> getRouters();

    void updatePassword(UpdatePasswordReq req);
}
