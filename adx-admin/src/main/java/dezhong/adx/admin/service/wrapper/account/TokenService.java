package com.dezhong.adx.admin.service.wrapper.account;

import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;

import jakarta.servlet.http.HttpServletRequest;

public interface TokenService {

    /**
     * 获取用户
     *
     * @param request HttpServletRequest
     * @return LoginRes
     */
    LoginRes getAuthUser(HttpServletRequest request);

    /**
     * 获取账户类型id,如 channelId,dspId,systemId
     *
     * @return 类型编号
     */
    Integer getAccountTypeId();

    /**
     * 创建令牌
     *
     * @param loginRes 用户信息
     * @return 令牌
     */
    String createToken(LoginRes loginRes);

    /**
     * 验证令牌有效期，相差不足20分钟，自动刷新缓存
     *
     * @param loginRes 用户信息
     */
    void verifyToken(LoginRes loginRes);

    /**
     * 删除用户信息
     *
     * @param token token
     */
    void delLoginUser(String token);
}
