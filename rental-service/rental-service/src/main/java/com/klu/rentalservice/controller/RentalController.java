package com.klu.rentalservice.controller;

import com.klu.rentalservice.model.Rental;
import com.klu.rentalservice.repository.RentalRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rentals")
public class RentalController {

    private final RentalRepository rentalRepository;

    public RentalController(RentalRepository rentalRepository) {
        this.rentalRepository = rentalRepository;
    }

    // GET - Get all rentals
    @GetMapping
    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }

    // GET - Get rental by ID
    @GetMapping("/{id}")
    public Rental getRentalById(@PathVariable int id) {
        return rentalRepository.findById(id).orElse(null);
    }

    // POST - Add rental
    @PostMapping
    public Rental addRental(@RequestBody Rental rental) {
        return rentalRepository.save(rental);
    }

    // PUT - Update rental
    @PutMapping("/{id}")
    public Rental updateRental(@PathVariable int id, @RequestBody Rental rental) {

        Rental existingRental = rentalRepository.findById(id).orElse(null);

        if (existingRental == null) {
            return null;
        }

        existingRental.setBookId(rental.getBookId());
        existingRental.setStudentName(rental.getStudentName());
        existingRental.setIssueDate(rental.getIssueDate());
        existingRental.setReturnDate(rental.getReturnDate());

        return rentalRepository.save(existingRental);
    }

    // DELETE - Delete rental
    @DeleteMapping("/{id}")
    public String deleteRental(@PathVariable int id) {

        if (!rentalRepository.existsById(id)) {
            return "Rental not found";
        }

        rentalRepository.deleteById(id);

        return "Rental deleted successfully";
    }
}