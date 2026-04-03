package com.emre.privacycontrol.service;

import com.emre.privacycontrol.dto.request.AccountRequestDto;
import com.emre.privacycontrol.dto.response.AccountResponseDto;

import java.util.List;

public interface AccountService {

    AccountResponseDto createAccount(AccountRequestDto request);

    List<AccountResponseDto> getUserAccounts(Long userId);

    AccountResponseDto getAccountById(Long accountId);

}