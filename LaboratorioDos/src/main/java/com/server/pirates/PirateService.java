package com.server.pirates;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class PirateService {

    private final PirateRepository pirateRepository;

    public PirateService(PirateRepository pirateRepository) {
        this.pirateRepository = pirateRepository;
    }

    public List<Pirate> findAll() {
        return pirateRepository.findAll();
    }

    public Pirate findById(UUID id) {
        return pirateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pirata no encontrado con id: " + id));
    }

    @Transactional
    public Pirate create(Pirate pirate) {
        return pirateRepository.save(pirate);
    }

    @Transactional
    public Pirate update(UUID id, Pirate updated) {
        Pirate existing = findById(id);
        existing.setName(updated.getName());
        existing.setBounty(updated.getBounty());
        existing.setCrew(updated.getCrew());
        existing.setIsAlive(updated.getIsAlive());
        return pirateRepository.save(existing);
    }

    @Transactional
    public void delete(UUID id) {
        Pirate existing = findById(id);
        pirateRepository.delete(existing);
    }
}