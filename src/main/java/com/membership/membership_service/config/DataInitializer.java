package com.membership.membership_service.config;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.membership.membership_service.Entity.BillingPeriod;
import com.membership.membership_service.Entity.Plan;
import com.membership.membership_service.Entity.Tier;
import com.membership.membership_service.Repository.PlanRepository;
import com.membership.membership_service.Repository.TierRepository;

@Component
public class DataInitializer implements CommandLineRunner {
    private final PlanRepository planRepository;
    private final TierRepository tierRepository;

    public DataInitializer(PlanRepository planRepository, TierRepository tierRepository) {
        this.planRepository = planRepository;
        this.tierRepository = tierRepository;
    }

    @Override
    public void run(String... args) {
        if (planRepository.count() == 0) {
            planRepository.saveAll(List.of(Plan.builder().name("Monthly").billingPeriod(BillingPeriod.MONTHLY).price(new BigDecimal("299")).active(true).build(), Plan.builder().name("Quarterly").billingPeriod(BillingPeriod.QUARTERLY).price(new BigDecimal("799")).active(true).build(), Plan.builder().name("Yearly").billingPeriod(BillingPeriod.YEARLY).price(new BigDecimal("2999")).active(true).build()));
        }
        if (tierRepository.count() == 0) {
            tierRepository.saveAll(List.of(Tier.builder().name("SILVER").rank(1).discountPercent(5).freeDelivery(false).description("Entry tier").build(), Tier.builder().name("GOLD").rank(2).discountPercent(10).freeDelivery(true).description("Mid tier").build(), Tier.builder().name("PLATINUM").rank(3).discountPercent(15).freeDelivery(true).description("Top tier").build()));
        }
    }
}
