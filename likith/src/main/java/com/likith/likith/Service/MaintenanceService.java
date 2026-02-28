package com.likith.likith.Service;

import com.likith.likith.Entity.Equipment;
import com.likith.likith.Entity.EquipmentStatus;
import com.likith.likith.Entity.MaintenanceLog;
import com.likith.likith.Repo.EquipmentRepo;
import com.likith.likith.Repo.MaintenanceRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceService {
    private final MaintenanceRepo maintenanceRepo;
    private final EquipmentRepo equipmentRepo;

    public MaintenanceLog addMaintenance(MaintenanceLog log) {

        Equipment equipment = equipmentRepo.findById(log.getEquipment().getId())
                .orElseThrow(() -> new RuntimeException("Equipment not found"));

        // Business Rule
        equipment.setStatus(EquipmentStatus.ACTIVE);
        equipment.setLastCleanedDate(log.getMaintenanceDate());

        equipmentRepo.save(equipment);

        return maintenanceRepo.save(log);
    }

    public List<MaintenanceLog> getHistory(Long equipmentId) {
        return maintenanceRepo.findEquipmentById(equipmentId);
    }
}
