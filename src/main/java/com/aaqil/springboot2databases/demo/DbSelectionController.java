package com.aaqil.springboot2databases.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/db")
public class DbSelectionController {

    private final DbSelectionService service;

    public DbSelectionController(DbSelectionService service) {
        this.service = service;
    }

    @GetMapping("/ping")
    public Map<String, Object> ping(@RequestParam TargetDb db) {
        return Map.of(
                "db", db,
                "result", service.ping(db)
        );
    }
}
