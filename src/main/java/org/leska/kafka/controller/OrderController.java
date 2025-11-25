package org.leska.kafka.controller;

import org.leska.kafka.model.Order;
import org.leska.kafka.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping(path = "/orders")
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    private final AtomicInteger orderIdCounter;

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderIdCounter = new AtomicInteger();
        this.orderService = orderService;
    }

    @PostMapping
    public void createOrder(@RequestBody Order order) {
        log.info("Create order called: order={}", order);

        int orderId = orderIdCounter.incrementAndGet();

        var productName = order.product() +
                ThreadLocalRandom.current().nextInt(100);

        var orderToSave = new Order(
                Integer.toString(orderId),
                productName,
                order.quantity()
        );

        orderService.saveOrder(orderToSave);
    }
}
