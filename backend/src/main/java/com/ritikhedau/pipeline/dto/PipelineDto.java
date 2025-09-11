package com.ritikhedau.pipeline.dto;

import lombok.Data;

public class PipelineDto {

    @Data
    public static class CreatePipelineRequest {
        private String name;
        private String description;
        private String stagesJson;
    }
}
