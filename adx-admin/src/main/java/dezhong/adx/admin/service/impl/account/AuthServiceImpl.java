package com.dezhong.adx.admin.service.impl.account;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.account.UpdatePasswordReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.account.RouterRes;
import com.dezhong.adx.admin.controller.bean.res.user.UserRes;
import com.dezhong.adx.admin.dao.entity.SysMenu;
import com.dezhong.adx.admin.dao.entity.UserAccount;
import com.dezhong.adx.admin.dao.mapper.UserAccountMapper;
import com.dezhong.adx.admin.service.wrapper.account.AuthService;
import com.dezhong.adx.admin.service.wrapper.account.SysMenuService;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.ServletUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * @author by cjf on 2021/06/21.
 */
@Slf4j
@Service
public class AuthServiceImpl implements AuthService {

    @Resource
    private AuthenticationManager authenticationManager;
    @Resource
    private TokenService tokenService;
    @Resource
    private SysMenuService sysMenuService;
    @Resource
    private UserAccountMapper userAccountMapper;


    @Override
    public UserRes login(String username, String password) {
        // 用户验证
        Authentication authentication;
        try {
            // 该方法会去调用UserDetailsServiceImpl.loadUserByUsername
            authentication = authenticationManager
                    .authenticate(new UsernamePasswordAuthenticationToken(username, password));
        } catch (BadCredentialsException e) {
            throw new ServiceException(SystemErrorEnum.ILLEGAL_USER);
        } catch (InternalAuthenticationServiceException e) {
            throw new ServiceException(e.getMessage());
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.LOGIN_ERROR, e);
        }
        LoginRes loginRes = (LoginRes) authentication.getPrincipal();
        UserRes userRes = new UserRes();
        userRes.setToken(tokenService.createToken(loginRes));
        userRes.setUserName(loginRes.getUser().getAccountName());
        userRes.setAccountType(loginRes.getUser().getAccountType());
        return userRes;
    }

    @Override
    public List<RouterRes> getRouters() {
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        UserAccount user = loginRes.getUser();
        List<SysMenu> menus = sysMenuService.selectMenuTreeByAccountId(user.getAccountId());
        return sysMenuService.buildMenus(menus);
    }

    @Override
    public void updatePassword(UpdatePasswordReq req) {

        try {
            LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
            UserAccount userAccount = userAccountMapper.selectOne(new QueryWrapper<UserAccount>().eq("account_id", loginRes.getUser().getAccountId()));
            if (Objects.nonNull(userAccount)) {
                if (new BCryptPasswordEncoder().matches(req.getPassword(), userAccount.getPassword())) {
                    userAccountMapper.update(UserAccount.builder().password(new BCryptPasswordEncoder().encode(req.getNewPassword())).build(), new QueryWrapper<UserAccount>().eq("account_id", loginRes.getUser().getAccountId()));
                } else {
                    throw new ServiceException(SystemErrorEnum.ILLEGAL_USER);
                }
            }
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.ILLEGAL_USER, e);
        }
    }
}
