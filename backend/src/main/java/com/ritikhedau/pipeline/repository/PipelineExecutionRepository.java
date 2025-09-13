package com.ritikhedau.pipeline.repository;

import com.ritikhedau.pipeline.entity.PipelineExecution;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PipelineExecutionRepository extends JpaRepository<PipelineExecution, Long> {
    List<PipelineExecution> findByPipelineId(Long pipelineId);
// minor tweak: performance check updates
}
