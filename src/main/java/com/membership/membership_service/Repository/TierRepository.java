package com.membership.membership_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.membership.membership_service.Entity.Tier;

public interface TierRepository extends JpaRepository<Tier, Long> {}