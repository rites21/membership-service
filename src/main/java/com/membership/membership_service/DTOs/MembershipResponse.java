package com.membership.membership_service.DTOs;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.membership.membership_service.Entity.MembershipStatus;

public record MembershipResponse(
        Long id,
        Long userId,
        Long planId,
        String planName,
        Long tierId,
        String tierName,
        LocalDate startDate,
        LocalDate endDate,
        MembershipStatus status,
        BigDecimal priceAtSubscribe,
        int discountPercent,
        boolean freeDelivery
) {}