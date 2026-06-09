package com.membership.membership_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.membership.membership_service.Entity.Membership;
import com.membership.membership_service.Entity.MembershipStatus;

public interface MembershipRepository extends JpaRepository<Membership, Long> {
    Optional<Membership> findByUserIdAndStatus(Long userId, MembershipStatus status);
    boolean existsByUserIdAndStatus(Long userId, MembershipStatus status);
}