package com.membership.membership_service.DTOs;


import java.math.BigDecimal;

import com.membership.membership_service.Entity.BillingPeriod;

public record PlanResponse(Long id, String name, BillingPeriod billingPeriod,
                           BigDecimal price, boolean active) {}