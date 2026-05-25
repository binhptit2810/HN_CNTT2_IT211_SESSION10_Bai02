package com.attraction.session10_bai02.controller;

import com.attraction.session10_bai02.dto.AccountRequest;
import com.attraction.session10_bai02.model.UserAccount;
import com.attraction.session10_bai02.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public UserAccount createAccount(
            @RequestBody AccountRequest request
    ) {

        return accountService.createAccount(request);
    }

}