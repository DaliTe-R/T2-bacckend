package com.health.controller;

import com.health.model.Family;
import com.health.repository.FamilyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/families")
@CrossOrigin(origins = "http://localhost:4200")
public class FamilyController {

    @Autowired
    private FamilyRepository familyRepository;

    @GetMapping
    public List<Family> getAllFamilies() {
        return familyRepository.findAll();
    }
}