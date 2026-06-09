package com.membership.membership_service.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.membership.membership_service.DTOs.ChangePlanRequest;
import com.membership.membership_service.DTOs.ChangeTierRequest;
import com.membership.membership_service.DTOs.MembershipResponse;
import com.membership.membership_service.DTOs.SubscribeRequest;
import com.membership.membership_service.Service.MembershipService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/memberships")
public class MembershipController {
    private final MembershipService membershipService;

    public MembershipController(MembershipService membershipService) {
        this.membershipService = membershipService;
    }

    @PostMapping("/subscribe")
    public ResponseEntity<MembershipResponse> subscribe(@Valid @RequestBody SubscribeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(membershipService.subscribe(request));
    }

    @GetMapping("/user/{userId}")
    public MembershipResponse getCurrentMembership(@PathVariable Long userId) {
        return membershipService.getCurrentMembership(userId);
    }

    @PatchMapping("/{id}/tier")
    public MembershipResponse changeTier(@PathVariable Long id, @Valid @RequestBody ChangeTierRequest request) {
        return membershipService.changeTier(id, request.tierId());
    }

    @PatchMapping("/{id}/plan")
    public MembershipResponse changePlan(@PathVariable Long id, @Valid @RequestBody ChangePlanRequest request) {
        return membershipService.changePlan(id, request.planId());
    }

    @PostMapping("/{id}/cancel")
    public MembershipResponse cancel(@PathVariable Long id) {
        return membershipService.cancel(id);
    }
}
