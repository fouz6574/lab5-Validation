package com.example.lab5q3ver2.Controller;

import com.example.lab5q3ver2.API.ApiResponse;
import com.example.lab5q3ver2.Model.Event;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {

    ArrayList<Event> events = new ArrayList<>();

    @PostMapping("/add")
    public ResponseEntity<?> addEvent(@RequestBody @Valid Event event, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        events.add(event);
        return ResponseEntity.status(200).body(new ApiResponse("Event added successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllEvents() {
        return ResponseEntity.status(200).body(events);
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateEvent(@PathVariable int index, @RequestBody @Valid Event event, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        events.set(index, event);
        return ResponseEntity.status(200).body(new ApiResponse("Event updated successfully"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteEvent(@PathVariable int index) {
        if (index < 0 || index >= events.size()) {
            return ResponseEntity.status(400).body(new ApiResponse("Invalid index"));
        }
        events.remove(index);
        return ResponseEntity.status(200).body(new ApiResponse("Event deleted successfully"));
    }

    @PutMapping("/change/{id}/{capacity}")
    public ResponseEntity<?> changeCapacity(@PathVariable String id, @PathVariable int capacity) {
        for (Event e : events) {
            if (e.getId().equalsIgnoreCase(id)) {
                e.setCapacity(capacity);
                return ResponseEntity.status(200).body(new ApiResponse("Event capacity updated successfully"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Event not found"));
    }

    @GetMapping("/search/{id}")
    public ResponseEntity<?> searchEvent(@PathVariable String id) {
        for (Event eve : events) {
            if (eve.getId().equalsIgnoreCase(id)) {
                return ResponseEntity.status(200).body(eve);
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Event not found"));
    }
}
