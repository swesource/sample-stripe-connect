package com.swesource.sample.stripe.connect.controller;

import com.google.gson.JsonSyntaxException;
import com.stripe.model.Event;
import com.stripe.net.ApiResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestWebhookController {

    @PostMapping("/webhook")
    public ResponseEntity<String> handleWebhook(@RequestBody String payload) {
        System.out.println("Received payload: " + payload);
        try {
            Event event = ApiResource.GSON.fromJson(payload, Event.class);
            IO.println("Event type: " + event.getType());
            // TODO: Check Stripe-Signature header
            //switch (event.getType()) {
            //    case "payment_intent.succeeded":
            //}
        } catch (JsonSyntaxException e) {
            System.out.println("⚠️  Webhook error while parsing basic request.");
            return ResponseEntity.badRequest().build(); // --> HTTP 400
        }
        return ResponseEntity.ok().build(); // --> HTTP 200
    }
}
