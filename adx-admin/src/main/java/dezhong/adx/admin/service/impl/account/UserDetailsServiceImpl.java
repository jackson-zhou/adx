package com.dezhong.adx.admin.service.impl.account;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.dao.entity.UserAccount;
import com.dezhong.adx.admin.dao.entity.UserChannel;
import com.dezhong.adx.admin.dao.entity.UserDsp;
import com.dezhong.adx.admin.support.exception.ServiceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;

/**
 * @author by cjf on 2021/06/21.
 */
@Slf4j
@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Resource
    private UserAccountServiceImpl userService;
    @Resource
    private UserDspServiceImpl userDspService;
    @Resource
    private UserChannelServiceImpl userChannelService;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserAccount user = userService.selectUserByUserName(username);
        if (ObjectUtil.isNull(user)) {
            log.info("登录用户：{} 不存在.", username);
            throw new UsernameNotFoundException("登录用户：" + username + " 不存在");
        } else if (user.getIsEnable() > 0) {
            log.info("登录用户：{} 已被停用.", username);
            throw new ServiceException("对不起，您的账号：" + username + " 已停用");
        }
        return createLoginUser(user);
    }

    public UserDetails createLoginUser(UserAccount user) {
        Integer accountTypeId = 0;
        if (1 == user.getAccountType()) {
            UserChannel userChannel = userChannelService.getOne(new QueryWrapper<UserChannel>()
                    .lambda().eq(UserChannel::getAccountId, user.getAccountId()));
            accountTypeId = userChannel.getChannelId();
        } else if (2 == user.getAccountType()) {
            UserDsp userDsp = userDspService.getOne(new QueryWrapper<UserDsp>()
                    .lambda().eq(UserDsp::getAccountId, user.getAccountId()));
            accountTypeId = userDsp.getDspId();
        }
        return new LoginRes(user,accountTypeId);
    }
}
