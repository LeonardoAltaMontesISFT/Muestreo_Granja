package com.blacmircrosystems.Peso_granja.entity;

import com.blacmircrosystems.Peso_granja.enums.DoseUnit;
import com.blacmircrosystems.Peso_granja.enums.TreatmenStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "treatment")
public class Treatment {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;
    @Column(nullable = false)
    private LocalDate dateApplication;
    @Column(nullable = false)
    private Integer applicationDays;
    @Column(nullable = false)
    private String medicationName;
    @Column(nullable = false)
    private Double doseAmount;
    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private LocalDateTime recordAt;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DoseUnit doseUnit;
    @Column(nullable = false)
    private String instructions;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TreatmenStatus status;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flock_id",nullable = false)
    private Flock flock;


}
