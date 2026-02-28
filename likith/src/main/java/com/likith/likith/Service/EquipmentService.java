package com.likith.likith.Service;

import com.likith.likith.Entity.Equipment;
import com.likith.likith.Entity.EquipmentStatus;
import com.likith.likith.Repo.EquipmentRepo;
import com.likith.likith.Repo.EquipmentTypeRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipmentService {
    private final EquipmentTypeRepo equipmentTypeRepo;
    private final EquipmentRepo equipmentRepo;

    public List<Equipment> getAll() {
        return equipmentRepo.findAll();
    }

    public Equipment create(Equipment equipment) {
        validateStatusRule(equipment);
        return equipmentRepo.save(equipment);
    }

    public Equipment update(Long id, Equipment updated) {
        Equipment existing = equipmentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipment not found"));

        validateStatusRule(updated);

        existing.setName(updated.getName());
        existing.setType(updated.getType());
        existing.setStatus(updated.getStatus());
        existing.setLastCleanedDate(updated.getLastCleanedDate());

        return equipmentRepo.save(existing);
    }

    public void delete(Long id) {
        equipmentRepo.deleteById(id);
    }

    private void validateStatusRule(Equipment equipment) {
        if (equipment.getStatus() == EquipmentStatus.ACTIVE &&
                equipment.getLastCleanedDate().isBefore(LocalDate.now().minusDays(30))) {
            throw new RuntimeException("Equipment cannot be ACTIVE if last cleaned is older than 30 days");
        }
    }

}
