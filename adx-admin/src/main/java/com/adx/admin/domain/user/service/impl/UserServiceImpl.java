package com.adx.admin.domain.user.service.impl;

import com.adx.admin.domain.user.dto.UserDTO;
import com.adx.admin.domain.user.dto.UserListRequest;
import com.adx.admin.domain.user.dto.UserListResponse;
import com.adx.admin.domain.user.repository.UserRepository;
import com.adx.admin.domain.user.service.UserService;
import com.adx.admin.domain.auth.model.UserAccount;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户管理服务实现
 */
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserListResponse list(UserListRequest request) {
        List<UserDTO> items = userRepository.findAll(request)
            .stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        
        Long total = userRepository.count(request);
        
        return UserListResponse.builder()
            .items(items)
            .total(total)
            .page(request.getPage())
            .pageSize(request.getPageSize())
            .build();
    }

    @Override
    public UserDTO getById(Integer accountId) {
        return userRepository.findById(accountId)
            .map(this::toDTO)
            .orElseThrow(() -> new RuntimeException("用户不存在: " + accountId));
    }

    @Override
    @Transactional
    public void create(UserDTO user) {
        UserAccount account = toEntity(user);
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            account.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        userRepository.save(account);
        // TODO: 保存角色关联
    }

    @Override
    @Transactional
    public void update(UserDTO user) {
        UserAccount account = userRepository.findById(user.getAccountId())
            .orElseThrow(() -> new RuntimeException("用户不存在: " + user.getAccountId()));
        
        account.setNickname(user.getNickname());
        account.setEmail(user.getEmail());
        account.setPhone(user.getPhone());
        account.setStatus(user.getStatus());
        
        userRepository.update(account);
        // TODO: 更新角色关联
    }

    @Override
    @Transactional
    public void updateStatus(Integer accountId, Integer status) {
        UserAccount account = userRepository.findById(accountId)
            .orElseThrow(() -> new RuntimeException("用户不存在: " + accountId));
        account.setStatus(status);
        userRepository.update(account);
    }

    @Override
    @Transactional
    public void updatePassword(Integer accountId, String password) {
        UserAccount account = userRepository.findById(accountId)
            .orElseThrow(() -> new RuntimeException("用户不存在: " + accountId));
        account.setPassword(passwordEncoder.encode(password));
        userRepository.update(account);
    }

    private UserDTO toDTO(UserAccount account) {
        return UserDTO.builder()
            .accountId(account.getAccountId())
            .username(account.getUsername())
            .nickname(account.getNickname())
            .email(account.getEmail())
            .phone(account.getPhone())
            .status(account.getStatus())
            .createTime(account.getCreateTime())
            .updateTime(account.getUpdateTime())
            .build();
    }

    private UserAccount toEntity(UserDTO dto) {
        return UserAccount.builder()
            .accountId(dto.getAccountId())
            .username(dto.getUsername())
            .password(dto.getPassword())
            .nickname(dto.getNickname())
            .email(dto.getEmail())
            .phone(dto.getPhone())
            .status(dto.getStatus())
            .build();
    }
}

