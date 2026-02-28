package com.likith.likith.Repo;

import com.likith.likith.Entity.MaintenanceLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaintenanceRepo extends JpaRepository<MaintenanceLog,Long> {
    List<MaintenanceLog> findEquipmentById(Long equipmentId);
}
