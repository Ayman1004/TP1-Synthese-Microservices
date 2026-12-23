package ma.formation.msa.accountservice.repository;

import ma.formation.msa.accountservice.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository
        extends JpaRepository<BankAccount, String> {
}
