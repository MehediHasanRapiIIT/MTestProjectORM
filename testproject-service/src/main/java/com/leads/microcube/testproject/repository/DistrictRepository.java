package com.leads.microcube.testproject.repository;

import com.leads.microcube.testproject.entity.District;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DistrictRepository extends JpaRepository<District, Long> {
    List<District> findByDivisionId(Long divisionId);
}
