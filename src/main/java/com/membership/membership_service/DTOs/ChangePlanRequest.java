package com.membership.membership_service.DTOs;

import jakarta.validation.constraints.NotNull;

public record ChangePlanRequest(@NotNull Long planId) {}
