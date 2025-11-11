package com.example.lab5q2ver2.Controller;

import com.example.lab5q2ver2.Api.ApiResponse;
import com.example.lab5q2ver2.Model.SystemTracker;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/system")
public class SystemTrackerController {

    ArrayList<SystemTracker> systems = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getSystems() {
        return ResponseEntity.status(200).body(systems);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addSystem(@RequestBody @Valid SystemTracker system, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        systems.add(system);
        return ResponseEntity.status(200).body(new ApiResponse("System added successfully"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateSystem(@PathVariable int index, @RequestBody @Valid SystemTracker system, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        systems.set(index, system);
        return ResponseEntity.status(200).body(new ApiResponse("System updated successfully"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteSystem(@PathVariable int index) {
        systems.remove(index);
        return ResponseEntity.status(200).body(new ApiResponse("System deleted successfully"));
    }

    @PutMapping("/changeStatus/{id}")
    public ResponseEntity<?> changeStatus(@PathVariable String id) {
        for (SystemTracker system : systems) {
            if (system.getId().equalsIgnoreCase(id)) {
                if (system.getStatus().equalsIgnoreCase("done")) {
                    system.setStatus("not done");
                } else {
                    system.setStatus("done");
                }
                return ResponseEntity.status(200).body(new ApiResponse("System status changed successfully"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("System not found"));
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchByTitle(@PathVariable String title) {
        for (SystemTracker system : systems) {
            if (system.getTitle().equalsIgnoreCase(title)) {
                return ResponseEntity.status(200).body(system);
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("System not found"));
    }

    @GetMapping("/company/{companyName}")
    public ResponseEntity<?> getByCompany(@PathVariable String companyName) {
        ArrayList<SystemTracker> companySystems = new ArrayList<>();
        for (SystemTracker system : systems) {
            if (system.getCompanyName().equalsIgnoreCase(companyName)) {
                companySystems.add(system);
            }
        }
        if (companySystems.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("No systems found for this company"));
        }
        return ResponseEntity.status(200).body(companySystems);
    }

}
