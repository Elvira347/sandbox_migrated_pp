package eu.nets.uni.apps.subscription.configuration;

import com.hazelcast.core.HazelcastInstance;
import eu.nets.uni.apps.subscription.verticle.SubscriptionConsumerVerticle;
import eu.nets.uni.apps.subscription.verticle.SubscriptionVerticle;
import eu.nets.uni.components.core.services.util.GenericJsonHelper;
import io.vertx.core.Vertx;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.EventListener;

@Configuration
public class SubscriptionConfiguration {

    @Autowired
    private SubscriptionVerticle subscriptionVerticle;

    @Autowired
    private SubscriptionConsumerVerticle subscriptionConsumerVerticle;

    @Autowired
    private Vertx vertx;

    @Autowired
    private HazelcastInstance hazelcastInstance;

    @Bean
    public GenericJsonHelper genericJsonHelper() {
        return new GenericJsonHelper();
    }
    @EventListener(ApplicationReadyEvent.class)
    public void applicationStarted() {

        vertx.deployVerticle(subscriptionVerticle);
        vertx.deployVerticle(subscriptionConsumerVerticle);

    }

}
