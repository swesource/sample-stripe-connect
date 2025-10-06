package com.swesource.sample.stripe.connect.service;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Account;
import com.stripe.model.Customer;
import com.stripe.model.CustomerSearchResult;
import com.stripe.model.PaymentIntent;
import com.stripe.net.RequestOptions;
import com.stripe.param.CustomerSearchParams;
import com.stripe.param.PaymentIntentCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class StripeConnectService {

    @Value("${STRIPE_SECRET_KEY}")
    private String stripeSecretKey;

    protected String getStripeSecretKey() {
        return stripeSecretKey;
    }

    public Customer findCustomerByEmail(String email) {
        Stripe.apiKey = stripeSecretKey;
        Customer customer;
        CustomerSearchParams params = CustomerSearchParams.builder().
                setQuery("email:'" + email + "'").build();
        try {
            CustomerSearchResult result = Customer.search(params);
            customer = !result.getData().isEmpty() ? result.getData().getFirst() : null;

            if (customer!=null) IO.println("Stripe customer: " + customer.getEmail());
            else IO.println("Stripe customer: null");

        } catch (StripeException e) {
            throw new RuntimeException(e);
        }
        return customer;
    }

    public Account findAccount(String accountId) {
        Stripe.apiKey = stripeSecretKey;
        Account account;
        try {
            account = Account.retrieve(accountId);
        } catch (StripeException e) {
            throw new RuntimeException(e);
        }
        return account;
    }

    public PaymentIntent createPaymentIntent(Long amount, String currency, String connectedAccountId) {
        Stripe.apiKey = stripeSecretKey;
        PaymentIntent paymentIntent;
        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                .setAmount(amount).setCurrency(currency).build();
        RequestOptions requestOptions = RequestOptions.builder().setStripeAccount(connectedAccountId).build();
        try {
            paymentIntent = PaymentIntent.create(params, requestOptions);
        } catch (StripeException e) {
            throw new RuntimeException(e);
        }
        return paymentIntent;

    }
}
