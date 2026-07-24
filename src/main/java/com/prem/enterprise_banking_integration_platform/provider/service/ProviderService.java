package com.prem.enterprise_banking_integration_platform.provider.service;

import com.prem.enterprise_banking_integration_platform.provider.entity.Provider;
import com.prem.enterprise_banking_integration_platform.provider.repository.ProviderRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ProviderService {

    private final ProviderRepository providerRepository;

    public ProviderService(ProviderRepository providerRepository) {
        this.providerRepository = providerRepository;
    }

    public Provider createProvider(Provider provider) {
        return providerRepository.save(provider);
    }

    public List<Provider> getAllProviders() {
    return providerRepository.findAll();
}
}
