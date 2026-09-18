package com.app.bank.ecea.service;

import com.app.bank.ecea.entity.BankEntity;
import com.app.bank.ecea.repository.BankAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BankEntityService {
    @Autowired
    BankAccountRepository bankAccountRepository;

    public BankEntity createAccount(BankEntity be) {
        return bankAccountRepository.save(be); // saving the data to the Database
    }

    public List<BankEntity> getAllAccounts() {
        return bankAccountRepository.findAll();
    }

    public BankEntity getAccount(int id) {
        return bankAccountRepository.findById(id).orElse(null);
    }

    public BankEntity updateAccount(BankEntity be){
        return bankAccountRepository.save(be);
    }

    public void deleteAccount(int id) {
        bankAccountRepository.deleteById(id);
    }
}
