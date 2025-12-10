package com.ti.jmsclientdemo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.core.JmsClient;
import org.springframework.stereotype.Service;

@Service
public class OrderMessagingService {
    private static final Logger logger = LoggerFactory.getLogger(OrderMessagingService.class);
    private final JmsClient jmsClient;

    public OrderMessagingService(JmsClient jmsClient) {
        this.jmsClient = jmsClient;
    }

    public void sendSimpleOrder(Order order){
        jmsClient.destination("order-service")
                .send(order);
    }

    public void sendPriorityOrder(Order order) {
        logger.info("Sending priority order with QoS settings: {}", order.orderId());

        jmsClient
                .destination("order-service")
                .withTimeToLive(300000)
                .withPriority(9)
                .withDeliveryDelay(1000)
                .send(order);
    }
}
