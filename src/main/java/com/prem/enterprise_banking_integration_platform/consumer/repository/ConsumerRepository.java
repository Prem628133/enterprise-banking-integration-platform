package com.prem.enterprise_banking_integration_platform.consumer.repository;

import com.prem.enterprise_banking_integration_platform.consumer.entity.Consumer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsumerRepository extends JpaRepository<Consumer, Long> {

}