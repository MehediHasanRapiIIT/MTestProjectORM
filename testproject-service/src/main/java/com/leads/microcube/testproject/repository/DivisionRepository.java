package com.leads.microcube.testproject.repository;

import com.leads.microcube.testproject.entity.Division;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DivisionRepository extends JpaRepository<Division, Long> {
    List<Division> findByCountryId(Long countryId);
}
