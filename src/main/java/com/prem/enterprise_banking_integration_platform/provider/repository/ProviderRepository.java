package com.prem.enterprise_banking_integration_platform.provider.repository;

import com.prem.enterprise_banking_integration_platform.provider.entity.Provider;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProviderRepository extends JpaRepository<Provider, Long> {
}