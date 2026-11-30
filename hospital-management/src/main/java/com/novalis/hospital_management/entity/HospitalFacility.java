package com.novalis.hospital_management.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "hospital_facilities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HospitalFacility {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "facility_id")
    private Long facilityId;

    @Column(name = "hospital_id", nullable = false)
    private Long hospitalId;

    @Column(name = "facility_name", nullable = false)
    private String facilityName;

    @Column(name = "facility_type", nullable = false)
    private String facilityType;

    @Column(name = "description")
    private String description;

    @Column(name = "floor_number")
    private String floorNumber;

    @Column(name = "room_count")
    private Integer roomCount;

    @Column(name = "status")
    private String status;
}