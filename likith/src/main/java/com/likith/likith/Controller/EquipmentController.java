package com.likith.likith.Controller;

import com.likith.likith.Entity.Equipment;
import com.likith.likith.Service.EquipmentService;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipment")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5177")
public class EquipmentController {

    private final EquipmentService equipmentService;

    @GetMapping
    public List<Equipment> getAll() {
        return equipmentService.getAll();
    }

        @PostMapping
        public ResponseEntity<Equipment> create(@RequestBody Equipment equipment) {
            return new ResponseEntity<>(equipmentService.create(equipment), HttpStatus.CREATED);
        }

        @PutMapping("/{id}")
        public Equipment update(@PathVariable Long id, @RequestBody Equipment equipment) {
            return equipmentService.update(id, equipment);
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<?> delete(@PathVariable Long id) {
            equipmentService.delete(id);
            return ResponseEntity.noContent().build();
        }
}

