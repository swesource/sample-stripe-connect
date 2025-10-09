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

    /**
     * Find a (top-level) Customer, with a given email, of the platform
     * @param email
     * @return
     */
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

    /**
     * Find a Customer, with a given email, of a Connected Account
     * @param email
     * @param accountId
     * @return
     */
    public Customer findCustomerOfConnectedAccountByEmail(String email, String accountId) {
        Stripe.apiKey = stripeSecretKey;
        Customer customer;
        RequestOptions requestOptions = RequestOptions.builder()
                .setStripeAccount(accountId).build();
        CustomerSearchParams params = CustomerSearchParams.builder().
                setQuery("email:'" + email + "'").build();
        try {
            CustomerSearchResult result = Customer.search(params, requestOptions);
            customer = !result.getData().isEmpty() ? result.getData().getFirst() : null;

            if (customer!=null) IO.println("Stripe customer: " + customer.getEmail());
            else IO.println("Stripe customer: null");

        } catch (StripeException e) {
            throw new RuntimeException(e);
        }
        return customer;
    }

    /**
     * Find a Connected Account with a given ID
     * @param accountId ID of Connected Account
     * @return The Account with the given ID, or null if the given ID has no corresponding Account found
     */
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

    /**
     * Create a PaymentIntent
     * @param amount
     * @param currency
     * @param connectedAccountId
     * @return
     */
    public PaymentIntent createPaymentIntent(Long amount, String currency, String connectedAccountId) {
        Stripe.apiKey = stripeSecretKey;
        PaymentIntent paymentIntent;
        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()

                .setAmount(amount)
                .setCurrency(currency)
                .setAutomaticPaymentMethods(
                        PaymentIntentCreateParams.AutomaticPaymentMethods.builder().setEnabled(true).build()
                )
                .build();
        RequestOptions requestOptions = RequestOptions.builder().setStripeAccount(connectedAccountId).build();
        try {
            paymentIntent = PaymentIntent.create(params, requestOptions);
        } catch (StripeException e) {
            throw new RuntimeException(e);
        }
        return paymentIntent;

    }
}
