package com.attraction.session10_bai02.service;


import com.attraction.session10_bai02.dto.AccountRequest;
import com.attraction.session10_bai02.model.User;
import com.attraction.session10_bai02.model.UserAccount;
import com.attraction.session10_bai02.repository.UserAccountRepository;
import com.attraction.session10_bai02.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountService {

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    public UserAccount createAccount(AccountRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new RuntimeException("Khong tim thay user"));

        UserAccount account = new UserAccount(
                null,
                user,
                request.getBalance()
        );

        log.info(
                "Tao tai khoan thanh cong cho userId={}",
                user.getId()
        );

        return accountRepository.save(account);
    }

}