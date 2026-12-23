package ma.formation.msa.accountservice;

import ma.formation.msa.accountservice.clients.CustomerRestClient;
import ma.formation.msa.accountservice.entities.*;
import ma.formation.msa.accountservice.repository.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
import java.util.UUID;

@SpringBootApplication
@EnableFeignClients
public class AccountServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner initAccounts(
            AccountRepository repository,
            CustomerRestClient customerClient) {

        return args -> {
            for (Customer customer : customerClient.getAllCustomers()) {
                for (AccountType type : AccountType.values()) {

                    BankAccount account = new BankAccount(
                        UUID.randomUUID().toString(),
                        Math.round(Math.random() * 8000000) / 100.0,
                        LocalDate.now(),
                        type,
                        "MAD",
                        customer.id()
                    );

                    repository.save(account);
                }
            }
        };
    }
}
