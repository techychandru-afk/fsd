package com.example.demo.repository;

import com.example.demo.model.FIR;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FIRRepository extends JpaRepository<FIR, Integer> {
}