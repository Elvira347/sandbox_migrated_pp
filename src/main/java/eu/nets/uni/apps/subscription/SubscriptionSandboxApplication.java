package eu.nets.uni.apps.subscription;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Profile;

@SpringBootApplication
@Profile("sandbox")
public class SubscriptionSandboxApplication {

    public static void main(String[] args) {
        SpringApplication.run(SubscriptionSandboxApplication.class, args);
    }

}
