package eu.nets.uni.apps.subscription.verticle;

import eu.nets.uni.components.core.services.model.BinRange;
import eu.nets.uni.components.core.services.model.DeliveryChannel;
import eu.nets.uni.components.core.services.model.Subscription;
import eu.nets.uni.components.core.services.util.GenericJsonHelper;
import io.vertx.rxjava.core.AbstractVerticle;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Profile;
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
        List<Subscription> subscriptions = new ArrayList<>();

        Subscription subscription = new Subscription();
        BinRange binRange = new BinRange();
        subscription.setBinRanges(Arrays.asList(binRange));
        binRange.setStartNumber("100000");
        binRange.setEndNumber("999999");
        subscription.setSubscriptionLabelName("Sandbox");
        subscription.setDeliveryChannel(new DeliveryChannel());
        subscription.getDeliveryChannel().setInternalOutputQueueName("sandbox");
        subscription.setUniCriteria(Collections.emptySet());
        subscriptions.add(subscription);
        subscription.setAgreementId(UUID.randomUUID().toString());
        subscription.setCertificates(Collections.EMPTY_SET);

        log.info("Publishing subscriber list with size: {}", subscriptions.size());

        vertx.eventBus()
                .publish(
                        "all-subscribers",
                        genericJsonHelper.toJson("Subscription", subscriptions));
    }

}

