package com.prem.enterprise_banking_integration_platform.consumer.service;

import com.prem.enterprise_banking_integration_platform.consumer.entity.Consumer;
import com.prem.enterprise_banking_integration_platform.consumer.repository.ConsumerRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

    private final ConsumerRepository consumerRepository;

    public ConsumerService(ConsumerRepository consumerRepository) {
        this.consumerRepository = consumerRepository;
    }

    public Consumer createConsumer(Consumer consumer) {
        return consumerRepository.save(consumer);
    }

    public List<Consumer> getAllConsumers() {
        return consumerRepository.findAll();
    }

    public Consumer getConsumerById(Long id) {
        return consumerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consumer not found with id: " + id));
    }
}
