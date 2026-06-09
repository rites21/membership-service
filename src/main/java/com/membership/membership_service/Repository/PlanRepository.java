package com.membership.membership_service.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.membership.membership_service.Entity.Plan;

public interface PlanRepository extends JpaRepository<Plan, Long> {
    List<Plan> findByActiveTrue();
}