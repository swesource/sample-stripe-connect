package com.swesource.sample.stripe.connect.controller;

import com.stripe.model.Account;
import com.stripe.model.Customer;
import com.swesource.sample.stripe.connect.service.StripeConnectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RestClientController {

    @Autowired
    private StripeConnectService stripeConnectService;

    @GetMapping("/customer/{email}")
    public void findCustomerByEmail(@PathVariable("email") String email) {
        IO.println("Email             = " + email);
        Customer customer = stripeConnectService.findCustomerOfConnectedAccountByEmail(email, "");
    }

    @GetMapping("/account")
    public ResponseEntity<String> findAccount(String accountId) {
        Account account = stripeConnectService.findAccount(accountId);
        return new ResponseEntity<>(account.getBusinessProfile().getName(), HttpStatus.OK);
    }

    @PostMapping("/pi")
    public void createPaymentIntent( ) {
        stripeConnectService.createPaymentIntent(300L, "sek", "");
    }
}
