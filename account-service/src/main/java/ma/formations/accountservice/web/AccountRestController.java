package ma.formations.accountservice.web;

import lombok.RequiredArgsConstructor;
import ma.formations.accountservice.clients.CustomerRestClient;
import ma.formations.accountservice.entities.BankAccount;
import ma.formations.accountservice.repositories.AccountRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class AccountRestController {

    private final AccountRepository accountRepository;
    private final CustomerRestClient customerRestClient;

    @GetMapping("/accounts")
    public List<BankAccount> accounts() {
        return accountRepository.findAll();
    }

    @GetMapping("/accounts/{id}")
    public BankAccount account(@PathVariable Long id) {
        BankAccount bankAccount = accountRepository.findById(id).orElseThrow();
        bankAccount.setCustomerId(
                customerRestClient.findCustomerById(bankAccount.getCustomerId()).getId()
        );
        return bankAccount;
    }
}
