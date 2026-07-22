package com.prem.enterprise_banking_integration_platform.consumer.controller;

import com.prem.enterprise_banking_integration_platform.consumer.entity.Consumer;
import com.prem.enterprise_banking_integration_platform.consumer.service.ConsumerService;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/consumers")
public class ConsumerController {

    private final ConsumerService consumerService;

    public ConsumerController(ConsumerService consumerService) {
        this.consumerService = consumerService;
    }

    @PostMapping
    public Consumer createConsumer(@RequestBody Consumer consumer) {
        return consumerService.createConsumer(consumer);
    }

    @GetMapping
    public List<Consumer> getAllConsumers() {
        return consumerService.getAllConsumers();
    }

    @GetMapping("/{id}")
    public Consumer getConsumerById(@PathVariable Long id) {
        return consumerService.getConsumerById(id);
    }
}
