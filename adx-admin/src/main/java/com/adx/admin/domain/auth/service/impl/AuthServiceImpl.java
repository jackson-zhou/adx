package com.adx.admin.domain.auth.service.impl;

import com.adx.admin.domain.auth.dto.RouterResponse;
import com.adx.admin.domain.auth.dto.UpdatePasswordRequest;
import com.adx.admin.domain.auth.model.UserAccount;
import com.adx.admin.domain.auth.repository.UserAccountRepository;
import com.adx.admin.domain.auth.service.AuthService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserAccountRepository userAccountRepository;
    private final PasswordEncoder passwordEncoder;
    private final RedisTemplate<String, String> redisTemplate;
    private final SecretKey secretKey;
    private final long expiration;

    public AuthServiceImpl(
        UserAccountRepository userAccountRepository,
        PasswordEncoder passwordEncoder,
        RedisTemplate<String, String> redisTemplate,
        @Value("${jwt.secret}") String secret,
        @Value("${jwt.expiration}") long expiration
    ) {
        this.userAccountRepository = userAccountRepository;
        this.passwordEncoder = passwordEncoder;
        this.redisTemplate = redisTemplate;
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expiration = expiration;
    }

    @Override
    public String login(String username, String password) {
        Optional<UserAccount> userOpt = userAccountRepository.findByUsername(username);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("用户名或密码错误");
        }
        
        UserAccount user = userOpt.get();
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }
        
        if (user.getStatus() != null && user.getStatus() != 0) {
            throw new RuntimeException("账户已被禁用");
        }
        
        String token = generateToken(user);
        redisTemplate.opsForValue().set("token:" + token, user.getAccountId().toString(), Duration.ofMillis(expiration));
        return token;
    }

    @Override
    public UserAccount getCurrentUser(String token) {
        String userId = redisTemplate.opsForValue().get("token:" + token);
        if (userId == null) {
            throw new RuntimeException("Token 已过期或无效");
        }
        
        try {
            Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token);
        } catch (Exception e) {
            throw new RuntimeException("Token 无效", e);
        }
        
        return userAccountRepository.findById(Integer.parseInt(userId))
            .orElseThrow(() -> new RuntimeException("用户不存在"));
    }

    @Override
    public void logout(String token) {
        redisTemplate.delete("token:" + token);
    }

    @Override
    public List<RouterResponse> getRouters(String token) {
        // 获取当前用户
        UserAccount user = getCurrentUser(token);
        
        // TODO: 实现菜单查询和路由构建逻辑
        // 这里先返回一个空列表，后续可以根据用户权限查询菜单并构建路由
        return new ArrayList<>();
    }

    @Override
    public void updatePassword(String token, UpdatePasswordRequest request) {
        // 获取当前用户
        UserAccount user = getCurrentUser(token);
        
        // 验证旧密码
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("旧密码错误");
        }
        
        // 更新密码
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userAccountRepository.update(user);
    }

    private String generateToken(UserAccount user) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration);
        
        return Jwts.builder()
            .subject(user.getUsername())
            .claim("accountId", user.getAccountId())
            .issuedAt(now)
            .expiration(expiryDate)
            .signWith(secretKey)
            .compact();
    }
}

