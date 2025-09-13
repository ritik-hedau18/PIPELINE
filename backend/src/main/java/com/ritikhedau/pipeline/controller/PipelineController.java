package com.ritikhedau.pipeline.controller;

import com.ritikhedau.pipeline.entity.DataPipeline;
import com.ritikhedau.pipeline.repository.DataPipelineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pipelines")
public class PipelineController {
    @Autowired
    private DataPipelineRepository repository;

    @GetMapping
    public ResponseEntity<List<DataPipeline>> list() {
        return ResponseEntity.ok(repository.findAll());
    }

    @PostMapping
    public ResponseEntity<DataPipeline> create(@RequestBody DataPipeline pipeline) {
        return ResponseEntity.ok(repository.save(pipeline));
    }
}