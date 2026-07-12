package org.example.ticketbookingsystem.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "booking")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer-email")
    private String customerEmail;

    @Column(name = "ticket-count")
    private Integer ticketCount;

    @Column(name = "status")
    private String status;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "event_id")
    private Event event;
}
