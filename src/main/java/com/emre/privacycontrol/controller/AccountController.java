package com.emre.privacycontrol.controller;

import com.emre.privacycontrol.dto.request.AccountRequestDto;
import com.emre.privacycontrol.dto.response.AccountResponseDto;
import com.emre.privacycontrol.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<AccountResponseDto> createAccount(
            @RequestBody AccountRequestDto request) {

        return ResponseEntity.ok(accountService.createAccount(request));
    }

    // GET USER ACCOUNTS
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AccountResponseDto>> getUserAccounts(
            @PathVariable Long userId) {

        return ResponseEntity.ok(accountService.getUserAccounts(userId));
    }

    // GET SINGLE ACCOUNT
    @GetMapping("/{id}")
    public ResponseEntity<AccountResponseDto> getAccountById(
            @PathVariable Long id) {

        return ResponseEntity.ok(accountService.getAccountById(id));
    }
}
