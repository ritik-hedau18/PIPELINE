package com.ritikhedau.pipeline.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pipeline_templates")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PipelineTemplate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private String description;

    @Column(columnDefinition = "TEXT")
    private String stagesJson;

    private Boolean isDefault;
}
