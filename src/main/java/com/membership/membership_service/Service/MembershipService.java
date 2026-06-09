package com.membership.membership_service.Service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.membership.membership_service.DTOs.MembershipResponse;
import com.membership.membership_service.DTOs.SubscribeRequest;
import com.membership.membership_service.Entity.BillingPeriod;
import com.membership.membership_service.Entity.Membership;
import com.membership.membership_service.Entity.MembershipStatus;
import com.membership.membership_service.Entity.Plan;
import com.membership.membership_service.Entity.Tier;
import com.membership.membership_service.Exception.BusinessException;
import com.membership.membership_service.Exception.ResourceNotFoundException;
import com.membership.membership_service.Repository.MembershipRepository;

import jakarta.transaction.Transactional;

@Service
public class MembershipService {
    private final MembershipRepository membershipRepository;
    private final UserService userService;
    private final CatalogService catalogService;

    public MembershipService(MembershipRepository membershipRepository, UserService userService, CatalogService catalogService) {
        this.membershipRepository = membershipRepository;
        this.userService = userService;
        this.catalogService = catalogService;
    }

    @Transactional
    public MembershipResponse subscribe(SubscribeRequest request) {
        userService.getUserOrThrow(request.userId());
        Plan plan = catalogService.getPlanOrThrow(request.planId());
        if (!plan.isActive()) {
            throw new BusinessException("Plan is not active: " + plan.getName());
        }
        Tier tier = catalogService.getTierOrThrow(request.tierId());
        if (membershipRepository.existsByUserIdAndStatus(request.userId(), MembershipStatus.ACTIVE)) {
            throw new BusinessException("User already has an active membership");
        }
        LocalDate start = LocalDate.now();
        LocalDate end = calculateEndDate(start, plan.getBillingPeriod());
        Membership membership = Membership.builder().userId(request.userId()).planId(plan.getId()).tierId(tier.getId()).startDate(start).endDate(end).status(MembershipStatus.ACTIVE).priceAtSubscribe(plan.getPrice()).build();
        return toResponse(membershipRepository.save(membership), plan, tier);
    }

    public MembershipResponse getCurrentMembership(Long userId) {
        userService.getUserOrThrow(userId);
        Membership membership = membershipRepository.findByUserIdAndStatus(userId, MembershipStatus.ACTIVE).orElseThrow(() -> new ResourceNotFoundException("No active membership for user: " + userId));
        Plan plan = catalogService.getPlanOrThrow(membership.getPlanId());
        Tier tier = catalogService.getTierOrThrow(membership.getTierId());
        return toResponse(membership, plan, tier);
    }

    @Transactional
    public MembershipResponse changeTier(Long membershipId, Long newTierId) {
        Membership membership = getActiveMembershipOrThrow(membershipId);
        Tier currentTier = catalogService.getTierOrThrow(membership.getTierId());
        Tier newTier = catalogService.getTierOrThrow(newTierId);
        if (currentTier.getId().equals(newTier.getId())) {
            throw new BusinessException("Membership is already on tier: " + newTier.getName());
        }
        membership.setTierId(newTier.getId());
        Plan plan = catalogService.getPlanOrThrow(membership.getPlanId());
        return toResponse(membershipRepository.save(membership), plan, newTier);
    }

    @Transactional
    public MembershipResponse changePlan(Long membershipId, Long newPlanId) {
        Membership membership = getActiveMembershipOrThrow(membershipId);
        Plan newPlan = catalogService.getPlanOrThrow(newPlanId);
        if (!newPlan.isActive()) {
            throw new BusinessException("Plan is not active: " + newPlan.getName());
        }
        if (membership.getPlanId().equals(newPlan.getId())) {
            throw new BusinessException("Membership is already on plan: " + newPlan.getName());
        }
        // Choice: keep original endDate, only swap billing plan reference
        membership.setPlanId(newPlan.getId());
        Tier tier = catalogService.getTierOrThrow(membership.getTierId());
        return toResponse(membershipRepository.save(membership), newPlan, tier);
    }

    @Transactional
    public MembershipResponse cancel(Long membershipId) {
        Membership membership = getActiveMembershipOrThrow(membershipId);
        membership.setStatus(MembershipStatus.CANCELLED);
        Plan plan = catalogService.getPlanOrThrow(membership.getPlanId());
        Tier tier = catalogService.getTierOrThrow(membership.getTierId());
        return toResponse(membershipRepository.save(membership), plan, tier);
    }

    private Membership getActiveMembershipOrThrow(Long id) {
        Membership m = membershipRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Membership not found: " + id));
        if (m.getStatus() != MembershipStatus.ACTIVE) {
            throw new BusinessException("Membership is not active");
        }
        if (m.getEndDate().isBefore(LocalDate.now())) {
            throw new BusinessException("Membership has expired");
        }
        return m;
    }

    private LocalDate calculateEndDate(LocalDate start, BillingPeriod period) {
        return switch (period) {
            case MONTHLY -> start.plusMonths(1);
            case QUARTERLY -> start.plusMonths(3);
            case YEARLY -> start.plusYears(1);
        };
    }

    private MembershipResponse toResponse(Membership m, Plan plan, Tier tier) {
        return new MembershipResponse(m.getId(), m.getUserId(), plan.getId(), plan.getName(), tier.getId(), tier.getName(), m.getStartDate(), m.getEndDate(), m.getStatus(), m.getPriceAtSubscribe(), tier.getDiscountPercent(), tier.isFreeDelivery());
    }
}
