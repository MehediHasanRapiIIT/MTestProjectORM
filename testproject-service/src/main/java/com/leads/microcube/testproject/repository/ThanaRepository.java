package com.leads.microcube.testproject.repository;

import com.leads.microcube.testproject.entity.Thana;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ThanaRepository extends JpaRepository<Thana, Long> {
    List<Thana> findByDistrictId(Long districtId);
}
