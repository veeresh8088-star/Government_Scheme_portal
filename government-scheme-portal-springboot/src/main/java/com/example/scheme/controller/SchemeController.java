package com.example.scheme.controller;

import com.example.scheme.model.Scheme;
import com.example.scheme.repository.SchemeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schemes")
public class SchemeController {
    private final SchemeRepository repo;
    public SchemeController(SchemeRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Scheme> all() { return repo.findAll(); }

    @PostMapping
    public Scheme create(@RequestBody Scheme s) { return repo.save(s); }
}
