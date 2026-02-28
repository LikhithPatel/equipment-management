package com.likith.likith.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class MaintenanceLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "equipment_Id")
    private Equipment equipment;

    private LocalDate maintenanceDate;
    private String notes;
    private String performedBy;
}
