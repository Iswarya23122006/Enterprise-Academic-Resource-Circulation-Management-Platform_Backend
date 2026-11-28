package com.klu.fineservice.repository;

import com.klu.fineservice.model.Fine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FineRepository extends JpaRepository<Fine, Integer> {
}