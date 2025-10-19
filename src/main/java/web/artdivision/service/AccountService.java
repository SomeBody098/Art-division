package web.artdivision.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import web.artdivision.model.Account;
import web.artdivision.repository.AccountRepository;

import java.util.UUID;


@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    public void save(Account account) {
        accountRepository.save(account);
    }

    public Account findByUsername(String username) {
        return accountRepository.findByName(username).orElseThrow();
    }

    public Account findById(UUID id) {
        return accountRepository.findById(id).orElseThrow();
    }

}
