package ma.formation.msa.accountservice.controllers;

import ma.formation.msa.accountservice.clients.CustomerRestClient;
import ma.formation.msa.accountservice.entities.*;
import ma.formation.msa.accountservice.repository.AccountRepository;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountRestController {

    private final AccountRepository repository;
    private final CustomerRestClient customerClient;
    private final CircuitBreakerFactory<?, ?> circuitBreakerFactory;

    public AccountRestController(
            AccountRepository repository,
            CustomerRestClient customerClient,
            CircuitBreakerFactory<?, ?> circuitBreakerFactory) {
        this.repository = repository;
        this.customerClient = customerClient;
        this.circuitBreakerFactory = circuitBreakerFactory;
    }

    @GetMapping
    public List<BankAccount> accountList() {
        return repository.findAll();
    }

    @GetMapping("/{accountId}")
    public BankAccount getBankAccountById(
            @PathVariable String accountId) {

        BankAccount account = repository.findById(accountId)
            .orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND));

        Customer customer = circuitBreakerFactory
            .create("customerService")
            .run(
                () -> customerClient.getCustomerById(
                    account.getCustomerId()),
                error -> new Customer(
                    account.getCustomerId(),
                    "Source not available",
                    "Source not available")
            );

        account.setCustomer(customer);
        return account;
    }
}
