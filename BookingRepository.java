package com.klu.controller;

import com.klu.model.Career;
import com.klu.service.CareerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/careers")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class CareerController {

    @Autowired
    private CareerService service;

    @PostMapping
    public Career addCareer(@RequestBody Career c) {
        return service.saveCareer(c);
    }

    @GetMapping
    public List<Career> getAllCareers() {
        return service.getAllCareers();
    }

    @GetMapping("/{id}")
    public Career getCareer(@PathVariable int id) {
        return service.getCareerById(id);
    }

    @PutMapping("/{id}")
    public Career updateCareer(@PathVariable int id, @RequestBody Career c) {
        return service.updateCareer(id, c);
    }

    @DeleteMapping("/{id}")
    public String deleteCareer(@PathVariable int id) {
        service.deleteCareer(id);
        return "Career deleted successfully";
    }
}