package com.dezhong.adx.admin.controller.bean.res.account;

import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.admin.dao.entity.UserAccount;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Set;

/**
 * @author by cjf on 2021/04/18.
 */
@Data
@ApiModel("登录响应")
public class LoginRes implements UserDetails {


    @ApiModelProperty("用户唯一标识")
    private String token;

    @ApiModelProperty("登录时间")
    private Long loginTime;

    @ApiModelProperty("过期时间")
    private Long expireTime;

    @ApiModelProperty("用户基本信息")
    private UserAccount user;

    @ApiModelProperty("权限列表")
    private Set<String> permissions;

    @ApiModelProperty("账号类型id， 如channelId,dspId,systemId")
    private Integer accountTypeId;


    public LoginRes(UserAccount user, Integer accountTypeId) {
        this.user = user;
        this.accountTypeId = accountTypeId;
    }

    @JSONField(serialize = false)
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return null;
    }

    @JSONField(serialize = false)
    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @JSONField(serialize = false)
    @Override
    public String getUsername() {
        return null;
    }

    /**
     * 账户是否未过期,过期无法验证
     */
    @JSONField(serialize = false)
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * 指定用户是否解锁,锁定的用户无法进行身份验证
     */
    @JSONField(serialize = false)
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    /**
     * 指示是否已过期的用户的凭据(密码),过期的凭据防止认证
     */
    @JSONField(serialize = false)
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * 是否可用 ,禁用的用户不能身份验证
     */
    @JSONField(serialize = false)
    @Override
    public boolean isEnabled() {
        return user.getIsEnable() <= 0;
    }
}
