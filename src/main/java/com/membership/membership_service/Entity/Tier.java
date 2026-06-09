package com.membership.membership_service.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tiers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false, unique = true)
    private int rank;

    @Column(nullable = false)
    private int discountPercent;

    @Column(nullable = false)
    private boolean freeDelivery;

    private String description;



}