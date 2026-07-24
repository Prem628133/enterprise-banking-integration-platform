package com.prem.enterprise_banking_integration_platform.provider.controller;

import com.prem.enterprise_banking_integration_platform.provider.entity.Provider;
import com.prem.enterprise_banking_integration_platform.provider.service.ProviderService;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/providers")
public class ProviderController {

    private final ProviderService providerService;

    public ProviderController(ProviderService providerService) {
        this.providerService = providerService;
    }

    @PostMapping
    public Provider createProvider(@RequestBody Provider provider) {
        return providerService.createProvider(provider);
    }

    @GetMapping
    public List<Provider> getAllProviders() {
        return providerService.getAllProviders();
    }
}