package com.swesource.sample.stripe.connect.controller;

import com.stripe.Stripe;
import com.stripe.model.Account;
import com.stripe.model.Customer;
import com.stripe.model.PaymentIntent;
import com.stripe.param.SetupIntentConfirmParams;
import com.swesource.sample.stripe.connect.service.StripeConnectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class RestClientController {

    @Autowired
    private StripeConnectService stripeConnectService;

    @GetMapping("/customer/{email}")
    public void findCustomerByEmail(@PathVariable("email") String email) {
        IO.println("Email             = " + email);
        Customer customer = stripeConnectService.findCustomerByEmail(email);
    }

    @GetMapping("/account")
    public ResponseEntity<String> findAccount(String accountId) {
        Account account = stripeConnectService.findAccount(accountId);
        return new ResponseEntity<>(account.getBusinessProfile().getName(), HttpStatus.OK);
    }

    public void createPaymentIntent( ) {

    }
}
