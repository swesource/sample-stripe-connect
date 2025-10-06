package com.swesource.sample.stripe.connect.service;

import com.stripe.model.Account;
import com.stripe.model.PaymentIntent;
import com.stripe.param.SetupIntentConfirmParams;
import com.swesource.sample.stripe.connect.service.StripeConnectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.Assert;

@SpringBootTest
public class StripeConnectServiceTest {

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
        String accountId = "acct_1SA7YU1IzcIvBYKL";
        Account account = stripeConnectService.findAccount(accountId);
        IO.println("Business type: " + account.getBusinessType());
        Assert.notNull(account, "Account object is null");
        Assert.isTrue(account.getBusinessType().contains("company"), "Business type not 'company'");

    }

    @Test
    public void testCreatePaymentIntent() {
        Long amount = 300L; // 3SEK is minimum!
        String currency = SetupIntentConfirmParams.PaymentMethodOptions.AcssDebit.Currency.USD.getValue();
        String connectedAccountId = "acct_1SA7YU1IzcIvBYKL";
        PaymentIntent paymentIntent = stripeConnectService.createPaymentIntent(amount, currency, connectedAccountId);
        Assert.notNull(paymentIntent, "PaymentIntent object is null");
    }
}
