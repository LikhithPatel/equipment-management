package com.likith.likith.Controller;

import com.likith.likith.Entity.MaintenanceLog;
import com.likith.likith.Service.MaintenanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5177")
public class MaintenanceController {
    private final MaintenanceService maintenanceService;

    @PostMapping("/maintenance")
    public MaintenanceLog add(@RequestBody MaintenanceLog log) {
        return maintenanceService.addMaintenance(log);
    }


    @GetMapping("/equipment/{id}/maintenance")
    public List<MaintenanceLog> history(@PathVariable Long id) {
        return maintenanceService.getHistory(id);
    }
}
