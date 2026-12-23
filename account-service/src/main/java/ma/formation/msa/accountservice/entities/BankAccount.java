package ma.formation.msa.accountservice.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class BankAccount {

    @Id
    private String id;
    private Double balance;
    private LocalDate createdAt;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    private String currency;
    private Long customerId;

    @Transient
    private Customer customer;

    public BankAccount() {}

    public BankAccount(String id, Double balance,
                       LocalDate createdAt, AccountType type,
                       String currency, Long customerId) {
        this.id = id;
        this.balance = balance;
        this.createdAt = createdAt;
        this.type = type;
        this.currency = currency;
        this.customerId = customerId;
    }

    public String getId() { return id; }
    public Double getBalance() { return balance; }
    public LocalDate getCreatedAt() { return createdAt; }
    public AccountType getType() { return type; }
    public String getCurrency() { return currency; }
    public Long getCustomerId() { return customerId; }
    public Customer getCustomer() { return customer; }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}
