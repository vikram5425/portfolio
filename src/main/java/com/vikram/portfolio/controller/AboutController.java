package com.vikram.portfolio.controller;

import com.vikram.portfolio.model.About;
import com.vikram.portfolio.service.AboutService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/about")
@CrossOrigin(origins = "*")
public class AboutController {

    private final AboutService aboutService;

    public AboutController(AboutService aboutService) {
        this.aboutService = aboutService;
    }

    // READ - Get About section (returns the single canonical record)
    @GetMapping
    public ResponseEntity<About> getAbout() {
        return aboutService.getAbout()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREATE / UPSERT - Saves About without creating duplicate records
    @PostMapping
    public ResponseEntity<?> saveAbout(@RequestBody About details) {
        try {
            return ResponseEntity.ok(aboutService.saveOrUpdateAbout(details));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to save About information."));
        }
    }

    // UPDATE (Singleton) - Updates existing About record, or creates it if none exists
    @PutMapping
    public ResponseEntity<?> updateAbout(@RequestBody About details) {
        try {
            return ResponseEntity.ok(aboutService.saveOrUpdateAbout(details));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to update About information."));
        }
    }

    // UPDATE (By ID) - Updates specific About record by ID
    @PutMapping("/{id}")
    public ResponseEntity<?> updateAboutById(@PathVariable Long id, @RequestBody About details) {
        try {
            return aboutService.updateAboutById(id, details)
                    .<ResponseEntity<?>>map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(Map.of("error", "About record not found.")));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to update About information."));
        }
    }
}
