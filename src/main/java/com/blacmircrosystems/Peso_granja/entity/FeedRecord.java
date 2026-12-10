package com.blacmircrosystems.Peso_granja.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "feed_record")
public class FeedRecord {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;
    @Column(nullable = false)
    private double amount;
    @Column(nullable = false)
    private double consumpPerBird;
    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private LocalDateTime recordAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flock_house_id",nullable = false)
    private FlockHouse flockHouse;
}
