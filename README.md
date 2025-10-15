Pom.xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.interpy.bancapp</groupId>
    <artifactId>bancapp</artifactId>
    <version>0.0.1-SNAPSHOT</version>
    <name>BancApp</name>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.2.2</version>
        <relativePath/>
    </parent>

    <properties>
        <java.version>17</java.version>
    </properties>

    <dependencies>
        <!-- Web -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>

        <!-- JPA / H2 -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>
        <dependency>
            <groupId>com.h2database</groupId>
            <artifactId>h2</artifactId>
            <scope>runtime</scope>
        </dependency>

        <!-- Optional: validation -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>

        <!-- Testing -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <!-- Spring Boot plugin -->
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>


Propierties
spring.datasource.url=jdbc:h2:mem:bancappdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.username=sa
spring.datasource.password=
spring.datasource.driverClassName=org.h2.Driver
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Show SQL for debug
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

Bancapp.Application.java
package com.interpy.bancapp.Mario.Suarez.bancapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BancAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(BancAppApplication.class, args);
    }
}
Costumer.java
package com.interpy.bancapp.Mario.Suarez.bancapp.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customers")
public class Customer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    @Column(unique = true)
    private String email;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Account> accounts = new ArrayList<>();

    public Customer() {}

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Account> getAccounts() { return accounts; }
    public void setAccounts(List<Account> accounts) { this.accounts = accounts; }
}

Account.java
package com.interpy.bancapp.Mario.Suarez.bancapp.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "accounts")
public class Account {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String number;
    private String type; // e.g., CHECKING, SAVINGS

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer owner;

    private BigDecimal balance = BigDecimal.ZERO;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Transaction> transactions = new ArrayList<>();

    public Account() {}

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Customer getOwner() { return owner; }
    public void setOwner(Customer owner) { this.owner = owner; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(java.math.BigDecimal balance) { this.balance = balance; }
    public List<Transaction> getTransactions() { return transactions; }
    public void setTransactions(List<Transaction> transactions) { this.transactions = transactions; }
}

Transaction.java 

package com.interpy.bancapp.Mario.Suarez.bancapp.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime timestamp;
    private String type; // DEPOSIT, WITHDRAW, TRANSFER
    private BigDecimal amount;
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id")
    private Account account;

    public Transaction() {
        this.timestamp = LocalDateTime.now();
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Account getAccount() { return account; }
    public void setAccount(Account account) { this.account = account; }
}

Costumer.repository.java
package com.interpy.bancapp.Mario.Suarez.bancapp.repository;

import com.interpy.bancapp.Mario.Suarez.bancapp.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByEmail(String email);
}

Account.repository.java
package com.interpy.bancapp.Mario.Suarez.bancapp.repository;

import com.interpy.bancapp.Mario.Suarez.bancapp.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByNumber(String number);
}

Transaction.repository.java

package com.interpy.bancapp.Mario.Suarez.bancapp.repository;

import com.interpy.bancapp.Mario.Suarez.bancapp.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}

Costumerservice.java
package com.interpy.bancapp.Mario.Suarez.bancapp.service;

import com.interpy.bancapp.Mario.Suarez.bancapp.model.Customer;
import java.util.List;

public interface CustomerService {
    Customer create(Customer customer);
    Customer update(Long id, Customer customer);
    Customer getById(Long id);
    List<Customer> getAll();
    void delete(Long id);
}

CostumerServiceImpl.java

package com.interpy.bancapp.Mario.Suarez.bancapp.service.impl;

import com.interpy.bancapp.Mario.Suarez.bancapp.model.Customer;
import com.interpy.bancapp.Mario.Suarez.bancapp.repository.CustomerRepository;
import com.interpy.bancapp.Mario.Suarez.bancapp.service.CustomerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repo;

    public CustomerServiceImpl(CustomerRepository repo) {
        this.repo = repo;
    }

    @Override
    public Customer create(Customer customer) {
        return repo.save(customer);
    }

    @Override
    public Customer update(Long id, Customer customer) {
        Customer existing = getById(id);
        existing.setFirstName(customer.getFirstName());
        existing.setLastName(customer.getLastName());
        existing.setEmail(customer.getEmail());
        return repo.save(existing);
    }

    @Override
    public Customer getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Customer not found: " + id));
    }

    @Override
    public List<Customer> getAll() {
        return repo.findAll();
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}

CostumerServiceImpl.java

package com.interpy.bancapp.Mario.Suarez.bancapp.service.impl;

import com.interpy.bancapp.Mario.Suarez.bancapp.model.Customer;
import com.interpy.bancapp.Mario.Suarez.bancapp.repository.CustomerRepository;
import com.interpy.bancapp.Mario.Suarez.bancapp.service.CustomerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repo;

    public CustomerServiceImpl(CustomerRepository repo) {
        this.repo = repo;
    }

    @Override
    public Customer create(Customer customer) {
        return repo.save(customer);
    }

    @Override
    public Customer update(Long id, Customer customer) {
        Customer existing = getById(id);
        existing.setFirstName(customer.getFirstName());
        existing.setLastName(customer.getLastName());
        existing.setEmail(customer.getEmail());
        return repo.save(existing);
    }

    @Override
    public Customer getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Customer not found: " + id));
    }

    @Override
    public List<Customer> getAll() {
        return repo.findAll();
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}

AccountService.java
package com.interpy.bancapp.Mario.Suarez.bancapp.service;

import com.interpy.bancapp.Mario.Suarez.bancapp.model.Account;
import java.util.List;

public interface AccountService {
    Account create(Account account);
    Account getById(Long id);
    List<Account> getAll();
    void delete(Long id);
}
AccountServiceImpl.java
package com.interpy.bancapp.Mario.Suarez.bancapp.service.impl;

import com.interpy.bancapp.Mario.Suarez.bancapp.model.Account;
import com.interpy.bancapp.Mario.Suarez.bancapp.repository.AccountRepository;
import com.interpy.bancapp.Mario.Suarez.bancapp.service.AccountService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AccountServiceImpl implements AccountService {
    private final AccountRepository repo;

    public AccountServiceImpl(AccountRepository repo) {
        this.repo = repo;
    }

    @Override
    public Account create(Account account) {
        return repo.save(account);
    }

    @Override
    public Account getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Account not found: " + id));
    }

    @Override
    public List<Account> getAll() {
        return repo.findAll();
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}

TransactionService.java
package com.interpy.bancapp.Mario.Suarez.bancapp.service;

import com.interpy.bancapp.Mario.Suarez.bancapp.model.Transaction;
import java.util.List;

public interface TransactionService {
    Transaction create(Transaction transaction);
    List<Transaction> getAll();
}

TransactionServiceImpl.java
package com.interpy.bancapp.Mario.Suarez.bancapp.service.impl;
