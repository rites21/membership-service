package com.membership.membership_service.DTOs;

import jakarta.validation.constraints.NotNull;

public record SubscribeRequest(
        @NotNull Long userId,
        @NotNull Long planId,
        @NotNull Long tierId
) {}
