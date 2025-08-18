package com.finalproject.travelbooking.travelservice.data.entity.base;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "travel_services")
@SuperBuilder
@NoArgsConstructor
@Getter
@Setter
public abstract class TravelServiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Type type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String place;

    @Column(nullable = false)
    private Integer capacity;

    @Column(name = "remaining_slots", nullable = false)
    private Integer remainingSlots;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    @ElementCollection
    @CollectionTable(name = "slot_details", joinColumns = @JoinColumn(name = "service_id"))
    @Column(name = "detail", nullable = false)
    @Builder.Default
    private Set<String> slotDetails = new HashSet<>();

    public enum Type {
        FLIGHT, HOTEL, TOUR;

        public static boolean isValidType(String type) {
            for (Type t : Type.values()) {
                if (t.name().equalsIgnoreCase(type)) {
                    return true;
                }
            }
            return false;
        }
    }

    public enum Status {ACTIVE, COMPLETED, EXPIRED}
}