package com.rainbowuniv.dummy.application;

import com.rainbowuniv.dummy.entity.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository extends JpaRepository<BankAccount, String> {

}
