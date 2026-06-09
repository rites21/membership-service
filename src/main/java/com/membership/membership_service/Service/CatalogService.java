package com.membership.membership_service.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.membership.membership_service.DTOs.PlanResponse;
import com.membership.membership_service.DTOs.TierResponse;
import com.membership.membership_service.Entity.Plan;
import com.membership.membership_service.Entity.Tier;
import com.membership.membership_service.Exception.ResourceNotFoundException;
import com.membership.membership_service.Repository.PlanRepository;
import com.membership.membership_service.Repository.TierRepository;

@Service
public class CatalogService {
    private final PlanRepository planRepository;
    private final TierRepository tierRepository;
    public CatalogService(PlanRepository planRepository, TierRepository tierRepository) {
        this.planRepository = planRepository;
        this.tierRepository = tierRepository;
    }
    public List<PlanResponse> getActivePlans() {
        return planRepository.findByActiveTrue().stream().map(this::toPlanResponse).toList();
    }
    public List<TierResponse> getAllTiers() {
        return tierRepository.findAll().stream().map(this::toTierResponse).toList();
    }
    public Plan getPlanOrThrow(Long id) {
        return planRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Plan not found: " + id));
    }
    public Tier getTierOrThrow(Long id) {
        return tierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tier not found: " + id));
    }
    private PlanResponse toPlanResponse(Plan p) {
        return new PlanResponse(p.getId(), p.getName(), p.getBillingPeriod(), p.getPrice(), p.isActive());
    }
    private TierResponse toTierResponse(Tier t) {
        return new TierResponse(t.getId(), t.getName(), t.getRank(),
                t.getDiscountPercent(), t.isFreeDelivery(), t.getDescription());
    }
}