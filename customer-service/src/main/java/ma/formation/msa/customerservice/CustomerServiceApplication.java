package ma.formation.msa.customerservice;

import ma.formation.msa.customerservice.entities.Customer;
import ma.formation.msa.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner initCustomers(CustomerRepository repository) {
        return args -> {
            repository.save(new Customer(
                "Amine", "Alami", "amine@example.com"));
            repository.save(new Customer(
                "Sara", "Bennani", "sara@example.com"));
        };
    }
}
