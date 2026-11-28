package com.klu.fineservice.controller;

import com.klu.fineservice.model.Fine;
import com.klu.fineservice.repository.FineRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fines")
public class FineController {

    private final FineRepository fineRepository;

    public FineController(FineRepository fineRepository) {
        this.fineRepository = fineRepository;
    }

    // GET - Get all fines
    @GetMapping
    public List<Fine> getAllFines() {
        return fineRepository.findAll();
    }

    // GET - Get fine by ID
    @GetMapping("/{id}")
    public Fine getFineById(@PathVariable int id) {
        return fineRepository.findById(id).orElse(null);
    }

    // POST - Add fine
    @PostMapping
    public Fine addFine(@RequestBody Fine fine) {
        return fineRepository.save(fine);
    }

    // PUT - Update fine
    @PutMapping("/{id}")
    public Fine updateFine(@PathVariable int id, @RequestBody Fine fine) {

        Fine existingFine = fineRepository.findById(id).orElse(null);

        if (existingFine == null) {
            return null;
        }

        existingFine.setRentalId(fine.getRentalId());
        existingFine.setStudentName(fine.getStudentName());
        existingFine.setAmount(fine.getAmount());
        existingFine.setPaid(fine.isPaid());

        return fineRepository.save(existingFine);
    }

    // DELETE - Delete fine
    @DeleteMapping("/{id}")
    public String deleteFine(@PathVariable int id) {

        if (!fineRepository.existsById(id)) {
            return "Fine not found";
        }

        fineRepository.deleteById(id);

        return "Fine deleted successfully";
    }
}