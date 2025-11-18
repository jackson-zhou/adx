package com.dezhong.adx.admin.service.impl.account;

import cn.hutool.core.util.IdUtil;
import com.dezhong.adx.admin.constant.Constants;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.support.redis.RedisCache;
import com.dezhong.adx.admin.util.ServletUtil;
import com.dezhong.adx.admin.util.StringUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * @author by cjf on 2021/06/17.
 */
@Service
public class TokenServiceImpl implements TokenService {
    // 令牌自定义标识
    private final String header = "Authorization";
    // 令牌秘钥
    private final String secret = "mcycgwwunkdpnrcctbaegwnnj";
    // 令牌有效期（默认30分钟）
    private final int expireTime = 60*12;
    @Resource
    private RedisCache redisCache;

    protected static final long MILLIS_SECOND = 1000;

    protected static final long MILLIS_MINUTE = 60 * MILLIS_SECOND;

    private static final Long MILLIS_MINUTE_TEN = 180 * MILLIS_MINUTE;


    @Override
    public LoginRes getAuthUser(HttpServletRequest request) {
        // 获取请求携带的令牌
        String token = getToken(request);
        if (StringUtils.isNotEmpty(token)) {
            Claims claims = parseToken(token);
            // 解析对应的权限以及用户信息
            String uuid = (String) claims.get(Constants.LOGIN_USER_KEY);
            String userKey = getTokenKey(uuid);
            return redisCache.getCacheObject(userKey);
        }
        return null;
    }

    @Override
    public Integer getAccountTypeId() {
        LoginRes res = this.getAuthUser(ServletUtil.getRequest());
        if (res == null) {
            throw new ServiceException(SystemErrorEnum.ILLEGAL_TOKEN);
        }
        return res.getAccountTypeId();
    }


    /**
     * 获取请求token
     *
     * @param request HttpServletRequest
     * @return token
     */
    private String getToken(HttpServletRequest request) {
        String token = request.getHeader(header);
        if (StringUtil.hasText(token) && token.startsWith(Constants.TOKEN_PREFIX)) {
            token = token.replace(Constants.TOKEN_PREFIX, "");
        }
        return token;
    }

    /**
     * 创建令牌
     *
     * @param loginRes 用户信息
     * @return 令牌
     */
    @Override
    public String createToken(LoginRes loginRes) {
        String token = IdUtil.fastUUID();
        loginRes.setToken(token);
        refreshToken(loginRes);
        Map<String, Object> claims = new HashMap<>();
        claims.put(Constants.LOGIN_USER_KEY, token);
        return createToken(claims);
    }

    /**
     * 验证令牌有效期，相差不足20分钟，自动刷新缓存
     *
     * @param loginRes 用户信息
     */
    @Override
    public void verifyToken(LoginRes loginRes) {
        long expireTime = loginRes.getExpireTime();
        long currentTime = System.currentTimeMillis();
        if (expireTime - currentTime <= MILLIS_MINUTE_TEN) {
            refreshToken(loginRes);
        }
    }

    @Override
    public void delLoginUser(String token) {
        if (StringUtils.isNotEmpty(token)) {
            String userKey = getTokenKey(token);
            redisCache.deleteObject(userKey);
        }
    }

    /**
     * 从数据声明生成令牌
     *
     * @param claims 数据声明
     * @return 令牌
     */
    private String createToken(Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims)
                .signWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)), SignatureAlgorithm.HS512)
                .compact();
    }

    /**
     * 刷新令牌有效期
     *
     * @param loginRes 登录信息
     */
    public void refreshToken(LoginRes loginRes) {
        loginRes.setLoginTime(System.currentTimeMillis());
        loginRes.setExpireTime(loginRes.getLoginTime() + expireTime * MILLIS_MINUTE);
        // 根据uuid将loginUser缓存
        String userKey = getTokenKey(loginRes.getToken());
        redisCache.setCacheObject(userKey, loginRes, expireTime, TimeUnit.MINUTES);
    }

    private String getTokenKey(String uuid) {
        return RedisConstants.LOGIN_TOKEN_KEY + uuid;
    }

    /**
     * 从令牌中获取数据声明
     *
     * @param token 令牌
     * @return 数据声明
     */
    private Claims parseToken(String token) {
        return Jwts.parser()
                .setSigningKey(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)))
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

}
