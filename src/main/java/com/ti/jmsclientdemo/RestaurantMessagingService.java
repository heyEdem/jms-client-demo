package com.ti.jmsclientdemo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class RestaurantMessagingService {
    private static final Logger logger = LoggerFactory.getLogger(RestaurantMessagingService.class);
    private static final String ORDER_QUEUE = "order-service";

    @JmsListener(destination = ORDER_QUEUE)
    public void receiveOrder(Order order){
        logger.info("Received order: {}", order);
    }
}
