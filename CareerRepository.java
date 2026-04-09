package com.klu.controller;

import com.klu.model.Counsellor;
import com.klu.service.CounsellorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/counsellors")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class CounsellorController {

    @Autowired
    private CounsellorService service;

    @PostMapping
    public Counsellor addCounsellor(@RequestBody Counsellor c) {
        return service.saveCounsellor(c);
    }

    @GetMapping
    public List<Counsellor> getAllCounsellors() {
        return service.getAllCounsellors();
    }

    @GetMapping("/{id}")
    public Counsellor getCounsellor(@PathVariable int id) {
        return service.getCounsellorById(id);
    }

    @GetMapping("/expertise/{exp}")
    public List<Counsellor> getByExpertise(@PathVariable String exp) {
        return service.getByExpertise(exp);
    }

    @PutMapping("/{id}")
    public Counsellor updateCounsellor(@PathVariable int id, @RequestBody Counsellor c) {
        return service.updateCounsellor(id, c);
    }

    @DeleteMapping("/{id}")
    public String deleteCounsellor(@PathVariable int id) {
        service.deleteCounsellor(id);
        return "Counsellor deleted successfully";
    }
}