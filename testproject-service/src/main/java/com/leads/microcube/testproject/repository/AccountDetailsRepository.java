package com.leads.microcube.testproject.repository;

import com.leads.microcube.testproject.entity.AccountDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountDetailsRepository extends JpaRepository<AccountDetails, Long> {

  void deleteByOfficeIdAndAccountSerial(Integer officeId, Long accountSerial);
}
