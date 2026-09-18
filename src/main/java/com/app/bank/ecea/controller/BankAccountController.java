package com.app.bank.ecea.controller;

import com.app.bank.ecea.component.BankAccount;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class BankAccountController {
    @GetMapping("bankaccount")
    public ResponseEntity<BankAccount> getBankAccount(){
        BankAccount bankAccount = new BankAccount(1, "Ram", 1000);
        return new ResponseEntity<>(bankAccount, HttpStatus.OK);
    }

    //http://localhost:8080/2/Rajan/2000
    @GetMapping("{id}/{name}/{amount}")
    public ResponseEntity<BankAccount> setBankAccount(@PathVariable("id") int id,
                                                      @PathVariable("name") String name,
                                                      @PathVariable("amount") int amount){
        BankAccount bankAccount = new BankAccount(id, name, amount);
        return new ResponseEntity<>(bankAccount, HttpStatus.OK);
    }

//    http://localhost:8080/query?id=3&name=reena&amount=3000
    @GetMapping("query")
    public ResponseEntity<BankAccount> bankAccountQuery(@RequestParam("id") int id,
                                                        @RequestParam("name") String name,
                                                        @RequestParam("amount") int amount){
        BankAccount bankAccount = new BankAccount(id, name, amount);
        return new ResponseEntity<>(bankAccount, HttpStatus.OK);
    }

    @PostMapping("create")
    public ResponseEntity<BankAccount> createAccount(@RequestBody BankAccount ba){
        System.out.println(ba.getId() + " " + ba.getName() + " " + ba.getAmount());
        return new ResponseEntity<>(ba, HttpStatus.OK);
    }

}
