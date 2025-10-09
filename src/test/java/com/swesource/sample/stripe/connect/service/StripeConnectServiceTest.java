package com.swesource.sample.stripe.connect.service;

import com.stripe.model.Account;
import com.stripe.model.Customer;
import com.stripe.model.PaymentIntent;
import com.stripe.param.SetupIntentConfirmParams;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.Assert;

@SpringBootTest
public class StripeConnectServiceTest {

    @Value("${TEST_ACCT_KEY}")
    private String accountKey;

    @Autowired
    StripeConnectService stripeConnectService;

    @Test
    public void testIsStripeSecretKey() {
        String stripeSecretKey = stripeConnectService.getStripeSecretKey();
        Assert.notNull(stripeSecretKey, "String object is null");
        Assert.isTrue(stripeSecretKey.contains("sk_"), "Not a secret key");
    }

    @Test
    public void testFindAccount() {
        String accountId = accountKey;
        Account account = stripeConnectService.findAccount(accountId);
        Assert.notNull(account, "Account object is null");
        IO.println("Business type: " + account.getBusinessType());
        Assert.isTrue(account.getBusinessType().contains("company"), "Business type not 'company'");
    }

    @Test
    public void findCustomerByEmail() {
        Customer customer = stripeConnectService.findCustomerByEmail("arnie@swesource.com");
        Assert.notNull(customer, "Customer object is null");
        IO.println("Customer name: " + customer.getName());
        IO.println("Customer obj : " + customer.getObject());
    }

    @Test
    public void findCustomerOfConnectedAccountByEmail() {
        Customer customer = stripeConnectService.findCustomerOfConnectedAccountByEmail("john.doe@swesource.com", accountKey);
        Assert.notNull(customer, "Customer object is null");
        IO.println("Customer name: " + customer.getName());
        IO.println("Customer obj : " + customer.getObject());
    }

    @Test
    public void testCreatePaymentIntent() {
        Long amount = 300L; // 3SEK is minimum!
        String currency = SetupIntentConfirmParams.PaymentMethodOptions.AcssDebit.Currency.USD.getValue();
        String connectedAccountId = accountKey;
        PaymentIntent paymentIntent = stripeConnectService.createPaymentIntent(amount, currency, connectedAccountId);
        Assert.notNull(paymentIntent, "PaymentIntent object is null");
        IO.println("PaymentIntent.clientSecret: " + paymentIntent.getClientSecret());
    }
}
