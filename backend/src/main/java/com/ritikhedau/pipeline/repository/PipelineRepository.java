package com.ritikhedau.pipeline.repository;

import com.ritikhedau.pipeline.entity.Pipeline;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PipelineRepository extends JpaRepository<Pipeline, Long> {
    List<com.ritikhedau.pipeline.entity.Pipeline> findByUserId(Long userId);
// minor tweak: performance check updates
// minor tweak: performance check updates
}
