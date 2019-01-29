package eu.nets.uni.apps.subscription.verticle;

import io.vertx.core.Future;
import io.vertx.core.json.JsonObject;
import io.vertx.rxjava.core.AbstractVerticle;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Log4j2
public class SubscriptionConsumerVerticle extends AbstractVerticle {

    @Autowired
    private SubscriptionVerticle subscriptionVerticle;

    @Override
    public void start(Future<Void> startFuture) {
        vertx.eventBus().<String>consumer("refresh-subscribers", message -> {
            JsonObject json = new JsonObject();
            log.info("Received request for refreshing all subscribers");
            log.info("Test");
            subscriptionVerticle.publishSubscribers();
            message.reply(json.put("message", "Accepted"));
        }).completionHandler(startFuture.completer());
    }
}
