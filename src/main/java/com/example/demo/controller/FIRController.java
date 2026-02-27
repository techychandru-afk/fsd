package com.example.demo.controller;

import com.example.demo.model.FIR;
import com.example.demo.repository.FIRRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fir")
@CrossOrigin(origins = "http://localhost:4200")
public class FIRController {

    @Autowired
    private FIRRepository firRepository;

    @GetMapping
    public List<FIR> getAllFIRs() {
        return firRepository.findAll();
    }

    @PostMapping
    public FIR addFIR(@RequestBody FIR fir) {
        fir.setFiledDate(java.time.LocalDateTime.now());
        fir.setStatus("Under Investigation");
        return firRepository.save(fir);
    }

    @PutMapping("/{id}")
    public FIR updateFIR(@PathVariable int id, @RequestBody FIR firDetails) {
        FIR fir = firRepository.findById(id).orElseThrow();
        fir.setStatus(firDetails.getStatus());
        fir.setAssignedOfficer(firDetails.getAssignedOfficer());
        return firRepository.save(fir);
    }

    @DeleteMapping("/{id}")
    public String deleteFIR(@PathVariable int id) {
        firRepository.deleteById(id);
        return "Deleted FIR with id: " + id;
    }
}