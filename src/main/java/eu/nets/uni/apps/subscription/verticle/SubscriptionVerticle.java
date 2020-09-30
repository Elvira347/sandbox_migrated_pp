package eu.nets.uni.apps.subscription.verticle;

import eu.nets.uni.components.core.services.util.GenericJsonHelper;
import eu.nets.uni.components.subscription.model.*;
import io.vertx.rxjava.core.AbstractVerticle;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@Log4j2
public class SubscriptionVerticle extends AbstractVerticle {

    @Autowired
    @Lazy
    private GenericJsonHelper genericJsonHelper;

    @Override
    public void start() {
        publishSubscribers();
    }

    public void publishSubscribers() {
        List<Subscriber> subscribers = new ArrayList<>();

        Subscriber subscriber = new Subscriber();
        subscriber.setId("123456");
        subscriber.setSapCustomerId("123456");
        Agreement agreement = new Agreement();
        agreement.setId(UUID.randomUUID().toString());
        agreement.setSubscriptions(createSubscriptions());
        agreement.setDeliveryChannel(new DeliveryChannel());
        // Don't change 'sandbox'. It us used for detecting sandbox in notifications
        agreement.getDeliveryChannel().setInternalOutputQueueName("sandbox");
        // Not possible in sandbox
        agreement.getDeliveryChannel().setUseTokenizedPans(false);
        subscriber.setAgreement(agreement);

        subscribers.add(subscriber);

        log.info("Publishing subscriber list with size: {}", subscribers.size());

        vertx.eventBus()
                .publish(
                        "all-subscribers",
                        genericJsonHelper.toJson("Subscriber", subscribers));
    }

    private Set<Subscription> createSubscriptions() {
        Subscription subscription = new Subscription();
        subscription.setActive(true);

        BinRange binRange = new BinRange();
        binRange.setActive(true);
        binRange.setStartNumber("100000");
        binRange.setEndNumber("999999");

        subscription.setSubscriptionLabelName("Sandbox");
        subscription.setUniCriteria(Collections.emptySet());
        subscription.setBinRanges(Collections.singletonList(binRange));

        HashSet subscriptionSet = new HashSet();
        subscriptionSet.add(subscription);
        return subscriptionSet;
    }

}

