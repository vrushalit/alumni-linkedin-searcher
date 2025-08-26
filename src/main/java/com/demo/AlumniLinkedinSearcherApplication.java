package com.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@SpringBootApplication
@RestController
@RequestMapping("/api/alumni")
public class AlumniLinkedinSearcherApplication {

    @Autowired
    private AlumniRepo repo;

    public static void main(String[] args) {
        SpringApplication.run(AlumniLinkedinSearcherApplication.class, args);
    }

    @PostMapping("/search")
    public List<Alumni> searchAlumni(@RequestBody AlumniReq req) {
        Alumni a1 = new Alumni();
        a1.setName("Vrushali T");
        a1.setRole(req.getDesignation());
        a1.setUniversity(req.getUniversity());
        a1.setYear(req.getPassoutYear());
        a1.setLocation("Pune");
        a1.setHeadline("Developer at Dista");

        repo.save(a1);

        return repo.findAll();
    }

    @GetMapping("/all")
    public List<Alumni> getAll() {
        return repo.findAll();
    }
}
