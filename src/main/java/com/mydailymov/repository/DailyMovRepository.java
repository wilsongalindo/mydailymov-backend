package com.mydailymov.repository;


import com.mydailymov.model.DailyMov;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DailyMovRepository extends JpaRepository<DailyMov, Long> {
    Page<DailyMov> findBycreationuser(Long usercreation, Pageable pageable);
}
