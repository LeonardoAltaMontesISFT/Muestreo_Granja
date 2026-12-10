package com.blacmircrosystems.Peso_granja.entity;

import com.blacmircrosystems.Peso_granja.enums.DailyActivityStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "daily_activity")
public class DailyActivity {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;
    @Column(nullable = false)
    private String title;
    @Column(nullable = false)
    private String description;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DailyActivityStatus status;
    @Column()
    private LocalDate completeAt;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veterinarian_id",nullable = false)
    private Veterinarian veterinarian;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "farm_manager_id",nullable = false)
    private FarmManager farmManager;

}
