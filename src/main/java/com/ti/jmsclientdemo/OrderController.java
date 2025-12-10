package com.ti.jmsclientdemo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderMessagingService orderMessagingService;

    public OrderController(OrderMessagingService orderMessagingService) {
        this.orderMessagingService = orderMessagingService;
    }

    @PostMapping("/simple")
    public ResponseEntity<String> sendSimpleOrder(@RequestBody Order order) {
        orderMessagingService.sendSimpleOrder(order);
        return ResponseEntity.ok("Order sent successfully. Id:" + order.orderId());
    }

    @PostMapping("/priority")
    public ResponseEntity<String> sendPriorityOrder(@RequestBody Order order) {
        orderMessagingService.sendPriorityOrder(order);
        return ResponseEntity.ok("Priority order sent successfully. Id:" + order.orderId());
    }
}
