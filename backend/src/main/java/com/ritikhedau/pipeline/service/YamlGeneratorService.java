package com.ritikhedau.pipeline.service;
import org.springframework.stereotype.Service;

@Service
public class YamlGeneratorService {
    public String performAction(String action) {
        return "Action '" + action + "' processed successfully in YamlGeneratorService.";
    }
}