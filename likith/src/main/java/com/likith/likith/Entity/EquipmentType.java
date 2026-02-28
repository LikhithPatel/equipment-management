package com.likith.likith.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="typeOfEquipment")
public class EquipmentType {
    @Id
    @GeneratedValue
    private Long id;

    @Column(unique=true)
    private String name;

}
