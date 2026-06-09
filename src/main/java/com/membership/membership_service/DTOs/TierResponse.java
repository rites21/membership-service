package com.membership.membership_service.DTOs;

public record TierResponse(Long id, String name, int rank,
                           int discountPercent, boolean freeDelivery, String description) {}