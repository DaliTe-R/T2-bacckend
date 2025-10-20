package com.health.controller;

import com.health.model.Laboratory;
import com.health.repository.LaboratoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/laboratories")
@CrossOrigin(origins = "http://localhost:4200")
public class LaboratoryController {

    @Autowired
    private LaboratoryRepository laboratoryRepository;

    @GetMapping
    public List<Laboratory> getAllLaboratories() {
        return laboratoryRepository.findAll();
    }
}