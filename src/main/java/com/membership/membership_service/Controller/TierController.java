package com.membership.membership_service.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.membership.membership_service.DTOs.TierResponse;
import com.membership.membership_service.Service.CatalogService;

@RestController
@RequestMapping("/api/tiers")
public class TierController {
    private final CatalogService catalogService;

    public TierController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping
    public List<TierResponse> listTiers() {
        return catalogService.getAllTiers();
    }
}