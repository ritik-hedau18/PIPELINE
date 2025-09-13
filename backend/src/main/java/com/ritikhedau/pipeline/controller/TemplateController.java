package com.ritikhedau.pipeline.controller;

import com.ritikhedau.pipeline.entity.PipelineTemplate;
import com.ritikhedau.pipeline.repository.PipelineTemplateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/templates")
public class TemplateController {
    @Autowired
    private PipelineTemplateRepository repository;

    @GetMapping
    public ResponseEntity<List<PipelineTemplate>> list() {
        return ResponseEntity.ok(repository.findAll());
    }

    @PostMapping
    public ResponseEntity<PipelineTemplate> create(@RequestBody PipelineTemplate template) {
        return ResponseEntity.ok(repository.save(template));
    }
}