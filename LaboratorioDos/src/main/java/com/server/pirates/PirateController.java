package com.server.pirates;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pirates")
public class PirateController {

    private final PirateService pirateService;

    public PirateController(PirateService pirateService) {
        this.pirateService = pirateService;
    }

    @GetMapping
    public ResponseEntity<List<Pirate>> getAll() {
        return ResponseEntity.ok(pirateService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pirate> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(pirateService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Pirate> create(@RequestBody Pirate pirate) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pirateService.create(pirate));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pirate> update(@PathVariable UUID id, @RequestBody Pirate pirate) {
        return ResponseEntity.ok(pirateService.update(id, pirate));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        pirateService.delete(id);
        return ResponseEntity.noContent().build();
    }
}