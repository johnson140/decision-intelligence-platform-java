package com.baraka.decision_intelligence_platform.business;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.Instant;


@Entity
@Table(name="Businesses")
public class Business
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    @NotBlank
    private String name;

    private String location;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @NotBlank
    @Column(nullable=false, unique = true)
    private String ownerPhone;



    public Business(){}

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
    }

    public Business(String name, String location, String ownerPhone)
    {

        this.name = name;
        this.location = location;
        this.ownerPhone = ownerPhone;

    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public String getOwnerPhone() {
        return ownerPhone;
    }

    public void setName(String name) {
        this.name = name;
    }



    public void setLocation(String location) {
        this.location = location;
    }

    public void setOwnerPhone(String ownerPhone) {
        this.ownerPhone = ownerPhone;
    }
}
