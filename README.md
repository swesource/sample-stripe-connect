

1. Create a Stripe account
2. Create a Stripe Sandbox
3. In the sandbox create and copy the secret key (starting with "sk_")
4. Set the environment variable STRIPE_SECRET_KEY <br/>`export STRIPE_SECRET_KEY=<sk_...>` or add it to the runtime in the IDE or Maven with a `-D`-flag 
5. Run unit tests with <br/>`mvn test -DSTRIPE_SECRET_KEY=<sk_...>`
6. Start service with<br/>`mvn spring-boot:run`