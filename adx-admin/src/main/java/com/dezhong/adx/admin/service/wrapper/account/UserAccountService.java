package com.dezhong.adx.admin.service.wrapper.account;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.account.permission.AddAccountReq;
import com.dezhong.adx.admin.controller.bean.req.account.permission.ListReq;
import com.dezhong.adx.admin.controller.bean.req.account.permission.UpdateAccountReq;
import com.dezhong.adx.admin.controller.bean.req.account.permission.UpdateAccountStatusReq;

import com.dezhong.adx.admin.controller.bean.res.account.permission.AdminCountListRes;
import com.dezhong.adx.admin.dao.entity.UserAccount;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;

/**
 * 账号表(WebUserAccount)表服务接口
 *
 * @author cjf
 * @since 2021-04-18 21:23:39
 */
public interface UserAccountService extends IService<UserAccount> {
    /** 登录接口 */
    LoginRes login(String account, String password);

    UserAccount selectUserByUserName(String username);


    /**
     * 获取管理员账号列表
     * @return
     */
    Page<AdminCountListRes> getAdminList(ListReq req);

    /**
     * 修改账号英文名字和密码。
     * @param req
     */
    void updateAccount(UpdateAccountReq req);

    /**
     * 修改账号禁用状态   账号状态, 0-正常，1-禁用
     * @param req
     */
    void updateStatus(UpdateAccountStatusReq req);

    /**
     * 添加账号信息
     * @param addDspReq
     */
    Integer addAccountInfo(AddAccountReq addDspReq);
    // @formatter:on

}
