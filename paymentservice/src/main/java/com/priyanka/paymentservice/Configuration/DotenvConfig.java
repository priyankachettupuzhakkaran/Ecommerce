package com.priyanka.paymentservice.Configuration;

import io.github.cdimascio.dotenv.Dotenv;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DotenvConfig {

    @PostConstruct
    public void loadEnv() {

        Dotenv dotenv = Dotenv.configure()
                .ignoreIfMissing()
                .load();

        System.setProperty(
                "STRIPE_SECRET_KEY",
                dotenv.get("STRIPE_SECRET_KEY")
        );
    }
}

