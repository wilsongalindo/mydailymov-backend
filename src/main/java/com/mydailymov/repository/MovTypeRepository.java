package com.mydailymov.repository;

import com.mydailymov.model.MovType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovTypeRepository extends JpaRepository<MovType, Long> {
}
