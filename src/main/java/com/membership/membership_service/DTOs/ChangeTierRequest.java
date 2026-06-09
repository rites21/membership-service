package com.membership.membership_service.DTOs;

import jakarta.validation.constraints.NotNull;

public record ChangeTierRequest(@NotNull Long tierId) {}