package com.ritikhedau.pipeline.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "pipeline_executions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PipelineExecution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long pipelineId;
    private String status; // RUNNING, SUCCESS, FAILED, CANCELLED
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;

    @Column(columnDefinition = "TEXT")
    private String logsJson; // Execution logs per stage
// minor tweak: performance check updates
}

// minor tweak: update verification rules and configs
