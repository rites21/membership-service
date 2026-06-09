package com.membership.membership_service.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.membership.membership_service.DTOs.PlanResponse;
import com.membership.membership_service.Service.CatalogService;

@RestController
@RequestMapping("/api/plans")
public class PlanController {
    private final CatalogService catalogService;

    public PlanController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping
    public List<PlanResponse> listPlans() {
        return catalogService.getActivePlans();
    }
}