package com.dezhong.adx.admin.service.impl.account;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.account.permission.AddAccountReq;
import com.dezhong.adx.admin.controller.bean.req.account.permission.ListReq;
import com.dezhong.adx.admin.controller.bean.req.account.permission.UpdateAccountReq;
import com.dezhong.adx.admin.controller.bean.req.account.permission.UpdateAccountStatusReq;
import com.dezhong.adx.admin.controller.bean.res.account.permission.AdminCountListRes;
import com.dezhong.adx.admin.dao.entity.SysUserRole;
import com.dezhong.adx.admin.dao.entity.UserAccount;
import com.dezhong.adx.admin.dao.mapper.SysUserRoleMapper;
import com.dezhong.adx.admin.dao.mapper.UserAccountMapper;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.service.wrapper.account.UserAccountService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
 * @author by cjf on 2021/04/18.
 */
@Service
@Slf4j
public class UserAccountServiceImpl extends ServiceImpl<UserAccountMapper, UserAccount> implements UserAccountService {

    @Resource
    private UserAccountMapper userAccountMapper;

    @Resource
    private SysUserRoleMapper sysUserRoleMapper;

    @Override
    public LoginRes login(String account, String password) {

        UserAccount userAccount = this.getOne(new QueryWrapper<>(UserAccount.builder()
                .account(account)
                .build()));
        if (userAccount == null) {
            throw new ServiceException(SystemErrorEnum.ILLEGAL_USER);
        }
        return null;
    }

    @Override
    public UserAccount selectUserByUserName(String username) {
        return this.getOne(new QueryWrapper<>(UserAccount.builder()
                .account(username)
                .build()));
    }



    @Override
    public Page<AdminCountListRes> getAdminList(ListReq req) {
        Page<AdminCountListRes> page = req.getPage(new Page<>(), "accountId");
        List<AdminCountListRes> adminCountLists = userAccountMapper.selectAdminList(page, req);
        return page.setRecords(adminCountLists);
    }

    @Override
    @Transactional
    public void updateAccount(UpdateAccountReq req) {
        log.info("修改账号密码或账号名：{}"+ JSON.toJSONString(req));

        // 更改账号密码
        userAccountMapper.update(null,new UpdateWrapper<UserAccount>().eq("account_id",req.getAccountId())
        .set(StringUtils.hasText(req.getPassword()),"password",new BCryptPasswordEncoder().encode(req.getPassword())));
        // 更改账号角色
        sysUserRoleMapper.delete(new QueryWrapper<SysUserRole>().eq("account_id",req.getAccountId()));
        req.getRoleIdList().forEach(i->sysUserRoleMapper.insert(new SysUserRole(req.getAccountId(),i) ) );
    }

    @Override
    public void updateStatus(UpdateAccountStatusReq req) {
        log.info("修改账号禁用状态：{}"+ JSON.toJSONString(req));

        userAccountMapper.update(null,new UpdateWrapper<UserAccount>()
                .lambda().eq(UserAccount::getAccountId,req.getAccountId())
                .set(UserAccount::getIsEnable,req.getIsEnable()));
    }

    @Override
    @Transactional
    public Integer addAccountInfo(AddAccountReq req) {
        log.info("添加账号信息：{}"+ JSON.toJSONString(req));

        // 校验账号是否存在。
        List<UserAccount> userAccounts = userAccountMapper.selectList(new QueryWrapper<UserAccount>().lambda().eq(UserAccount::getAccount, req.getAccount()));
        if (!CollectionUtils.isEmpty(userAccounts)) {
            throw new ServiceException("同名账号已经存在");
        }

        // 封装一个账号信息
        UserAccount userAccount = new UserAccount();
        userAccount.setAccount(req.getAccount());
        userAccount.setAccountName(req.getAccountName());
        userAccount.setPassword(new BCryptPasswordEncoder().encode(req.getPassword()));
        userAccount.setAccountType(0); // 默认内部人员。
        userAccount.setMailbox(StringUtils.hasText(req.getMailbox()) ? req.getMailbox() : "");

        // 插入账号信息
        userAccountMapper.insert(userAccount);
        // 分配角色
        req.getRoleIdList().forEach(i->sysUserRoleMapper.insert(new SysUserRole(userAccount.getAccountId().longValue(),i)));

        return userAccount.getAccountId();
    }


}
