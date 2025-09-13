package com.ritikhedau.pipeline.repository;

import com.ritikhedau.pipeline.entity.PipelineTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PipelineTemplateRepository extends JpaRepository<PipelineTemplate, Long> {
    List<PipelineTemplate> findByIsDefault(Boolean isDefault);
}
