package com.emre.privacycontrol.service.impl;

import com.emre.privacycontrol.dto.request.AccountRequestDto;
import com.emre.privacycontrol.dto.response.AccountResponseDto;
import com.emre.privacycontrol.entity.AccountEntity;
import com.emre.privacycontrol.mapper.AccountMapper;
import com.emre.privacycontrol.repository.AccountRepository;
import com.emre.privacycontrol.service.AccountService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;
    private final PasswordEncoder passwordEncoder;

    public AccountServiceImpl(AccountRepository accountRepository,
                              AccountMapper accountMapper,
                              PasswordEncoder passwordEncoder) {
        this.accountRepository = accountRepository;
        this.accountMapper = accountMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public AccountResponseDto createAccount(AccountRequestDto request) {
        AccountEntity entity = accountMapper.toEntity(request);

        int strength = calculatePasswordStrength(request.getEncryptedPassword());
        entity.setPasswordStrengthScore(strength);

        boolean reused = accountRepository.existsByUserIdAndEncryptedPassword(
                request.getUserId(),
                request.getEncryptedPassword()
        );
        entity.setIsPasswordReused(reused);

        String encodedPassword = passwordEncoder.encode(request.getEncryptedPassword());
        entity.setEncryptedPassword(encodedPassword);

        AccountEntity saved = accountRepository.save(entity);

        return accountMapper.toDto(saved);
    }

    @Override
    public List<AccountResponseDto> getUserAccounts(Long userId) {

        return accountRepository.findByUserId(userId)
                .stream()
                .map(accountMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public AccountResponseDto getAccountById(Long accountId) {

        AccountEntity entity = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        return accountMapper.toDto(entity);
    }

    private int calculatePasswordStrength(String password) {

        int score = 0;

        if (password == null) return 0;

        if (password.length() >= 8) score += 20;
        if (password.length() >= 12) score += 20;
        if (password.matches(".*[A-Z].*")) score += 20;
        if (password.matches(".*[0-9].*")) score += 20;
        if (password.matches(".*[!@#$%^&*()].*")) score += 20;

        return score;
    }
}